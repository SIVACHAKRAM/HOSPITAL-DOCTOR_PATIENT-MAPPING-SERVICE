package com.example.codingtest_4.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Duration;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handler(Exception ex)
    {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("message", "this is a global Exception");
        newMap.put("error", ex.getMessage());
        newMap.put("type", ex.getClass().getSimpleName());
        newMap.put("timeStamp", LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(AdmissionNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handler(AdmissionNotFoundException ex)
    {
        Map<String ,Object> newMap = new HashMap<>();
        newMap.put("message","this is a AdmissionNotFoundException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(BedTypeNotSupportedException.class)
    public ResponseEntity<Map<String,Object>> handler(BedTypeNotSupportedException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a BedTypeNotSupportedException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(DepartmentCapacityExceededException.class)
    public ResponseEntity<Map<String,Object>> handler(DepartmentCapacityExceededException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a DepartmentCapacityExceededException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(DoctorNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handler(DoctorNotFoundException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a DoctorNotFoundException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(DuplicateAdmissionException.class)
    public ResponseEntity<Map<String,Object>> handler(DuplicateAdmissionException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a DuplicateAdmissionException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(GlobalException.class)
    public ResponseEntity<Map<String,Object>> handler(GlobalException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a GlobalException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(InvalidAdmissionStatusException.class)
    public ResponseEntity<Map<String,Object>> handler(InvalidAdmissionStatusException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a InvalidAdmissionStatusException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(InvalidBedUpgradeException.class)
    public ResponseEntity<Map<String,Object>> handler(InvalidBedUpgradeException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a InvalidBedUpgradeException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(NoBedAvailableException.class)
    public ResponseEntity<Map<String,Object>> handler(NoBedAvailableException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a NoBedAvailableException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handler(PatientNotFoundException ex)
    {
        Map<String,Object> newMap = new HashMap<>();
        newMap.put("message","this is a PatientNotFoundException ");
        newMap.put("error",ex.getMessage());
        newMap.put("type",ex.getClass().getSimpleName());
        newMap.put("timeStamp",LocalDate.now());
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }
}
