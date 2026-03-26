package com.example.bankcards.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@ResponseStatus(value = NOT_FOUND)
public class BankCardNotFoundException extends RuntimeException{
    public BankCardNotFoundException(Long bankCardId) {
        super("BankCard with id - " + bankCardId + " is not found");
    }
}
