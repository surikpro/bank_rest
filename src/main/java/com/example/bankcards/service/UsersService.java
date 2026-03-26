package com.example.bankcards.service;

import com.example.bankcards.dto.bankCard.BankCardDto;
import com.example.bankcards.dto.user.UserDto;
import com.example.bankcards.dto.user.UserUpdateDto;

import java.util.List;

public interface UsersService {
    List<BankCardDto> findAllBankCardsOfUser(Long userId);
    List<BankCardDto> assignBankCardToUser(Long taskId, Long newUserId);

    UserDto findUserByUserId(Long userId);

    UserDto update(Long userId, UserUpdateDto userUpdateDto);

    void delete(Long userId);
}
