package com.example.codingtest_4.exceptions;

public class DepartmentCapacityExceededException extends RuntimeException {
    public DepartmentCapacityExceededException(String message) {
        super(message);
    }
}
