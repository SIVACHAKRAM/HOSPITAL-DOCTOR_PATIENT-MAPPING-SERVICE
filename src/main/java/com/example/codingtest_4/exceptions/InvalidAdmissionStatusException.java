package com.example.codingtest_4.exceptions;

public class InvalidAdmissionStatusException extends RuntimeException {
    public InvalidAdmissionStatusException(String message) {
        super(message);
    }
}
