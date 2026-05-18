package com.example.codingtest_4.controllers;

import com.example.codingtest_4.models.Doctor;
import com.example.codingtest_4.services.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController
{
    @Autowired
    DoctorService doctorService;

    @PostMapping
    public ResponseEntity<Doctor> addDoctor(@Valid @RequestBody Doctor doctor)
    {
        Doctor doctor1=  doctorService.addDoctor(doctor);
        return new ResponseEntity<>(doctor1, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Doctor> gettingDoctors()
    {
        return doctorService.getAllDoctors();
    }
}
