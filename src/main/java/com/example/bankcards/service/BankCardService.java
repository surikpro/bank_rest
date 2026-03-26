package com.example.bankcards.service;

import com.example.bankcards.dto.bankCard.BankCardCreateDto;
import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.dto.bankCard.BankCardUpdateDto;

public interface BankCardService {
    BankCardDto get(Long bankCardId);

    BankCardDto create(BankCardCreateDto bankCardCreateDto);

    BankCardDto update(Long bankCardId, BankCardUpdateDto bankCardUpdateDto);

    void delete(Long bankCardId);

}
