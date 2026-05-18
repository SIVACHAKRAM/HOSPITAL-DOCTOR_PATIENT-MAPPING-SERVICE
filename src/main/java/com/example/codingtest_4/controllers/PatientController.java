package com.example.codingtest_4.controllers;

import com.example.codingtest_4.models.Patient;
import com.example.codingtest_4.services.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController
{
    @Autowired
    PatientService patientService;

    @PostMapping
    public ResponseEntity<Patient> addPatient(Patient patient)
    {
        Patient patient1 = patientService.addPatient(patient);
        return new ResponseEntity<>(patient1, HttpStatus.CREATED);
    }

    @GetMapping()
    public List<Patient> getAllActivePatients()
    {
        List<Patient> patient = patientService.getAllPatients();
        return patient;
    }

    @GetMapping("/{id}")
    public Patient getById(String id)
    {
        return patientService.getAllPatientsById(id);
    }
}
