package com.dev.exception;

public class InvalidAccountNumber extends Exception {
    public InvalidAccountNumber(String message) {
        super(message);
    }
}