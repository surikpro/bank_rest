package com.example.bankcards.util.mappers;

import com.example.bankcards.dto.bankCard.BankCardCreateDto;
import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.dto.bankCard.BankCardUpdateDto;
import com.example.bankcards.entity.BankCard;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import static org.mapstruct.NullValuePropertyMappingStrategy.IGNORE;

@Mapper(componentModel = "spring")
public interface BankCardMapper {
    BankCardDto toBankCardDto(BankCard bankCard);
    BankCard fromBankCardUpdateDto(BankCardUpdateDto bankCardUpdateDto);
    BankCard fromBankCardCreateDto(BankCardCreateDto bankCardCreateDto);

    @BeanMapping(nullValuePropertyMappingStrategy = IGNORE)
    BankCard merge(@MappingTarget BankCard target, BankCard source);
}
