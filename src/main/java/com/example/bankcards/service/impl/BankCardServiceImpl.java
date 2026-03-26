package com.example.bankcards.service.impl;

import com.example.bankcards.dto.bankCard.BankCardCreateDto;
import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.dto.bankCard.BankCardUpdateDto;
import com.example.bankcards.entity.BankCard;
import com.example.bankcards.exception.BankCardNotFoundException;
import com.example.bankcards.repository.BankCardRepository;
import com.example.bankcards.service.BankCardService;
import com.example.bankcards.util.mappers.BankCardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BankCardServiceImpl implements BankCardService {

    private final BankCardRepository bankCardRepository;
    private final BankCardMapper bankCardMapper;

    @Override
    public BankCardDto get(Long bankCardId) {
        return Optional.of(bankCardId)
                .map(bankCardRepository::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .map(bankCardMapper::toBankCardDto)
                .orElseThrow(() -> new BankCardNotFoundException(bankCardId));

    }

    @Override
    public BankCardDto create(BankCardCreateDto bankCardCreateDto) {
        return Optional.of(bankCardCreateDto)
                .map(bankCardMapper::fromBankCardCreateDto)
                .map(bankCardRepository::save)
                .map(bankCardMapper::toBankCardDto)
                .orElseThrow();

    }

    @Override
    public BankCardDto update(Long bankCardId, BankCardUpdateDto bankCardUpdateDto) {
        return bankCardMapper.toBankCardDto(
                Optional.of(bankCardUpdateDto)
                        .map(bankCardMapper::fromBankCardUpdateDto)
                        .map(it -> bankCardMapper.merge(bankCardRepository.findById(bankCardId).get(), it))
                        .map(bankCardRepository::save)
                        .orElseThrow(() -> new BankCardNotFoundException(bankCardId)));
    }

    @Override
    public void delete(Long bankCardId) {
        final BankCard bankCardToDelete = bankCardRepository.findById(bankCardId)
                .orElseThrow(() -> new BankCardNotFoundException(bankCardId));
        bankCardRepository.delete(bankCardToDelete);
    }
}
