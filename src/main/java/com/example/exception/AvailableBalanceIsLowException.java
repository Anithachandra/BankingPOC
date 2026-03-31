package com.example.exception;

public class AvailableBalanceIsLowException extends RuntimeException {
    public AvailableBalanceIsLowException(String message) {
        super(message);
    }
}
