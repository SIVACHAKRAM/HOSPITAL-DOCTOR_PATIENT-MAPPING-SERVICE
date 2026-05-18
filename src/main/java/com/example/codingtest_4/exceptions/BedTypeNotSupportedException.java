package com.example.codingtest_4.exceptions;

public class BedTypeNotSupportedException extends RuntimeException {
    public BedTypeNotSupportedException(String message)
    {
        super(message);
    }
}
