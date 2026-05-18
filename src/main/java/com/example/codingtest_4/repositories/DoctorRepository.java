package com.example.codingtest_4.repositories;

import com.example.codingtest_4.models.Doctor;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DoctorRepository extends MongoRepository<Doctor , String>
{

}
