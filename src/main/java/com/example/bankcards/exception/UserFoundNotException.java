package com.example.bankcards.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@ResponseStatus(value = NOT_FOUND)
public class UserFoundNotException extends RuntimeException {
    public UserFoundNotException(Long userId) {
        super("User with id - " + userId + " is not found");
    }
}
