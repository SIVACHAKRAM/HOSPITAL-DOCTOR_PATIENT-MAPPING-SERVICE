package com.example.codingtest_4.services;

import com.example.codingtest_4.exceptions.PatientNotFoundException;
import com.example.codingtest_4.models.Patient;
import com.example.codingtest_4.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService
{
    @Autowired
    PatientRepository patientRepository;
    @Autowired
    MongoTemplate mongoTemplate;

    //adding patient
    public Patient addPatient(Patient patient)
    {
        if(patient.getPatientName().isEmpty()|| patient.getPatientName().isBlank())
        {
            throw new PatientNotFoundException("PatientName is Not Blank && Not Empty");
        }
        if(!patient.isActive())
        {
            throw new PatientNotFoundException("Patient is Not Active");
        }
        return patientRepository.save(patient);
    }

    //get all patients
    public List<Patient> getAllPatients()
    {
        return patientRepository.findAll();
    }

    //get all patientsById
    public Patient getAllPatientsById(String patientId)
    {
       return patientRepository.findById(patientId).orElseThrow(()->new PatientNotFoundException("patient id not found"));
    }

}
