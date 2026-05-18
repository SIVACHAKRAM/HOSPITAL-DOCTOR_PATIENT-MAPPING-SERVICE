package com.example.codingtest_4.exceptions;

public class NoBedAvailableException extends RuntimeException {
    public NoBedAvailableException(String message) {
        super(message);
    }
}
