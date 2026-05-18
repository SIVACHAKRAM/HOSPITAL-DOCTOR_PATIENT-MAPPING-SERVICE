package com.example.codingtest_4.services;

import com.example.codingtest_4.exceptions.DoctorNotFoundException;
import com.example.codingtest_4.models.Doctor;
import com.example.codingtest_4.repositories.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService
{
    @Autowired
    DoctorRepository doctorRepository;
    @Autowired
    MongoTemplate mongoTemplate;

    //adding doctor
    public Doctor addDoctor(Doctor doctor)
    {
        if(!doctor.isActive())
        {
            throw new DoctorNotFoundException("Doctor is Not Active");
        }
        return doctorRepository.save(doctor);
    }

    //get all doctors list
    public List<Doctor> getAllDoctors()
    {
        return doctorRepository.findAll();
    }
}