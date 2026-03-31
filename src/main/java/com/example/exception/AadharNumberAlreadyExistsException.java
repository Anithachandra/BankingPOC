package com.example.exception;

public class AadharNumberAlreadyExistsException extends RuntimeException {
    public AadharNumberAlreadyExistsException(String message) {

        super(message);
    }
}
