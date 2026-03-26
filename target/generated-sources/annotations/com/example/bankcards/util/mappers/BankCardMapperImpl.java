package com.example.bankcards.util.mappers;

import com.example.bankcards.dto.bankCard.BankCardCreateDto;
import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.dto.bankCard.BankCardDto.BankCardDtoBuilder;
import com.example.bankcards.dto.bankCard.BankCardUpdateDto;
import com.example.bankcards.entity.BankCard;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-25T18:28:22+0300",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 21.0.10 (Oracle Corporation)"
)
@Component
public class BankCardMapperImpl implements BankCardMapper {

    @Override
    public BankCard toBankCard(BankCardCreateDto bankCardCreateDto) {
        if ( bankCardCreateDto == null ) {
            return null;
        }

        BankCard bankCard = new BankCard();

        bankCard.setCardHolderName( bankCardCreateDto.getCardHolderName() );
        if ( bankCardCreateDto.getCardNumber() != null ) {
            bankCard.setCardNumber( String.valueOf( bankCardCreateDto.getCardNumber() ) );
        }
        bankCard.setCvv( bankCardCreateDto.getCvv() );
        bankCard.setType( bankCardCreateDto.getType() );
        bankCard.setUser( bankCardCreateDto.getUser() );

        return bankCard;
    }

    @Override
    public BankCardDto toBankCardDto(BankCard bankCard) {
        if ( bankCard == null ) {
            return null;
        }

        BankCardDtoBuilder bankCardDto = BankCardDto.builder();

        bankCardDto.cardId( bankCard.getCardId() );
        bankCardDto.cardNumber( bankCard.getCardNumber() );
        bankCardDto.cardHolderName( bankCard.getCardHolderName() );
        bankCardDto.cardBalance( bankCard.getCardBalance() );
        bankCardDto.expiryDate( bankCard.getExpiryDate() );
        bankCardDto.cvv( bankCard.getCvv() );
        bankCardDto.type( bankCard.getType() );
        bankCardDto.user( bankCard.getUser() );

        return bankCardDto.build();
    }

    @Override
    public BankCard fromBankCardUpdateDto(BankCardUpdateDto bankCardUpdateDto) {
        if ( bankCardUpdateDto == null ) {
            return null;
        }

        BankCard bankCard = new BankCard();

        bankCard.setCardId( bankCardUpdateDto.getCardId() );
        bankCard.setCardHolderName( bankCardUpdateDto.getCardHolderName() );
        bankCard.setCardNumber( bankCardUpdateDto.getCardNumber() );
        bankCard.setCardBalance( bankCardUpdateDto.getCardBalance() );
        bankCard.setExpiryDate( bankCardUpdateDto.getExpiryDate() );
        bankCard.setCvv( bankCardUpdateDto.getCvv() );
        bankCard.setType( bankCardUpdateDto.getType() );
        bankCard.setUser( bankCardUpdateDto.getUser() );

        return bankCard;
    }

    @Override
    public BankCard fromBankCardCreateDto(BankCardCreateDto bankCardCreateDto) {
        if ( bankCardCreateDto == null ) {
            return null;
        }

        BankCard bankCard = new BankCard();

        bankCard.setCardHolderName( bankCardCreateDto.getCardHolderName() );
        if ( bankCardCreateDto.getCardNumber() != null ) {
            bankCard.setCardNumber( String.valueOf( bankCardCreateDto.getCardNumber() ) );
        }
        bankCard.setCvv( bankCardCreateDto.getCvv() );
        bankCard.setType( bankCardCreateDto.getType() );
        bankCard.setUser( bankCardCreateDto.getUser() );

        return bankCard;
    }

    @Override
    public BankCard merge(BankCard target, BankCard source) {
        if ( source == null ) {
            return null;
        }

        if ( source.getCardId() != null ) {
            target.setCardId( source.getCardId() );
        }
        if ( source.getCardHolderName() != null ) {
            target.setCardHolderName( source.getCardHolderName() );
        }
        if ( source.getCardNumber() != null ) {
            target.setCardNumber( source.getCardNumber() );
        }
        if ( source.getCardBalance() != null ) {
            target.setCardBalance( source.getCardBalance() );
        }
        if ( source.getExpiryDate() != null ) {
            target.setExpiryDate( source.getExpiryDate() );
        }
        if ( source.getCvv() != null ) {
            target.setCvv( source.getCvv() );
        }
        if ( source.getType() != null ) {
            target.setType( source.getType() );
        }
        if ( source.getUser() != null ) {
            target.setUser( source.getUser() );
        }

        return target;
    }
}
