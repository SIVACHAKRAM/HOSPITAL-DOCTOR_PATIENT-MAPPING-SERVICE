package com.example.codingtest_4.exceptions;

public class AdmissionNotFoundException extends RuntimeException {
    public AdmissionNotFoundException(String message) {
        super(message);
    }
}
