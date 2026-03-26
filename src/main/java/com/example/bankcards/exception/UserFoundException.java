package com.example.bankcards.exception;

import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.http.HttpStatus.FOUND;

@ResponseStatus(value = FOUND)
public class UserFoundException extends RuntimeException {
    public UserFoundException(String email) {
        super("User with email - " + email + " already exists");
    }
}
