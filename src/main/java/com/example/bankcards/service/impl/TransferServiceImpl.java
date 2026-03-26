package com.example.bankcards.service.impl;

import com.example.bankcards.dto.transaction.TransferRequestDto;
import com.example.bankcards.dto.transaction.TransferResponseDto;
import com.example.bankcards.entity.BankCard;
import com.example.bankcards.entity.Transaction;
import com.example.bankcards.exception.InsufficientBalanceException;
import com.example.bankcards.exception.InvalidCardException;
import com.example.bankcards.repository.BankCardRepository;
import com.example.bankcards.repository.TransactionRepository;
import com.example.bankcards.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {
    private final BankCardRepository bankCardRepository;
    private final TransactionRepository transactionRepository;
    private final Logger logger = LoggerFactory.getLogger(TransferServiceImpl.class);

    @Transactional(rollbackFor = Exception.class)
    public TransferResponseDto transferMoney(TransferRequestDto transferRequestDto) {
        logger.info("Initiating transfer from {} to {} for amount {}",
                transferRequestDto.getSourceCardNumber(),
                transferRequestDto.getDestinationCardNumber(),
                transferRequestDto.getAmount());

        BankCard sourceCard = bankCardRepository.findByCardNumberWithLock(transferRequestDto.getSourceCardNumber())
                .orElseThrow(() -> new InvalidCardException("Source card not found: " + transferRequestDto.getSourceCardNumber()));

        BankCard destinationCard = bankCardRepository.findByCardNumberWithLock(transferRequestDto.getDestinationCardNumber())
                .orElseThrow(() -> new InvalidCardException("Destination card not found: " + transferRequestDto.getDestinationCardNumber()));

        validateCards(sourceCard, destinationCard, transferRequestDto);

        Transaction transaction = createTransactionRecord(sourceCard, destinationCard, transferRequestDto);

        try {
            performTransfer(sourceCard, destinationCard, transferRequestDto.getAmount());

            transaction.setTransactionStatus(Transaction.TransactionStatus.COMPLETED);
            transactionRepository.save(transaction);

            logger.info("Transfer completed successfully. Transaction reference: {}",
                    transaction.getTransactionReference());

            return createSuccessResponse(transaction);

        } catch (Exception e) {
            logger.error("Transfer failed: {}", e.getMessage());
            transaction.setTransactionStatus(Transaction.TransactionStatus.FAILED);
            transactionRepository.save(transaction);
            throw e;
        }
    }

    private void validateCards(BankCard sourceCard, BankCard destinationCard,
                               TransferRequestDto transferRequestDto) {
        if (sourceCard.getCardBalance().compareTo(transferRequestDto.getAmount()) < 0) {
            throw new InsufficientBalanceException(
                    String.format("Insufficient balance. Available: %s, Required: %s",
                            sourceCard.getCardBalance(), transferRequestDto.getAmount())
            );
        }

        if (sourceCard.getCardNumber().equals(destinationCard.getCardNumber())) {
            throw new IllegalArgumentException("Cannot transfer to the same card");
        }
    }

    private Transaction createTransactionRecord(BankCard sourceCard,
                                                BankCard destinationCard,
                                                TransferRequestDto request) {
        Transaction transaction = new Transaction();
        transaction.setTransactionReference(generateTransactionReference());
        transaction.setFromCard(sourceCard);
        transaction.setToCard(destinationCard);
        transaction.setAmount(request.getAmount());
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setTransactionStatus(Transaction.TransactionStatus.PENDING);
        transaction.setDescription(request.getDescription());

        return transactionRepository.save(transaction);
    }

    private void performTransfer(BankCard sourceCard, BankCard destinationCard,
                                 BigDecimal amount) {
        sourceCard.setCardBalance(sourceCard.getCardBalance().subtract(amount));
        bankCardRepository.save(sourceCard);

        destinationCard.setCardBalance(destinationCard.getCardBalance().add(amount));
        bankCardRepository.save(destinationCard);
    }

    private String generateTransactionReference() {
        return "TXN-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    private TransferResponseDto createSuccessResponse(Transaction transaction) {
        return new TransferResponseDto(
                transaction.getTransactionReference(),
                transaction.getFromCard().getCardNumber(),
                transaction.getToCard().getCardNumber(),
                transaction.getAmount(),
                transaction.getTransactionDate(),
                transaction.getTransactionStatus().toString(),
                "Transfer completed successfully"
        );
    }
}
