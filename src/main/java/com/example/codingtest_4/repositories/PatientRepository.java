package com.example.codingtest_4.repositories;

import com.example.codingtest_4.models.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PatientRepository extends MongoRepository<Patient,String>
{

}
