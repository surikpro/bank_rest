package com.example.bankcards.service;


import com.example.bankcards.dto.transaction.TransferRequestDto;
import com.example.bankcards.dto.transaction.TransferResponseDto;

public interface TransferService {
    TransferResponseDto transferMoney(TransferRequestDto transferRequestDto);

}
