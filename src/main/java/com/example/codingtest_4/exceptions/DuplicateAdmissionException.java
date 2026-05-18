package com.example.codingtest_4.exceptions;

public class DuplicateAdmissionException extends RuntimeException {
    public DuplicateAdmissionException(String message) {
        super(message);
    }
}
