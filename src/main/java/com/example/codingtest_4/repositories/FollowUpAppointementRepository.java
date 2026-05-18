package com.example.codingtest_4.repositories;

import com.example.codingtest_4.models.FollowUpAppointment;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FollowUpAppointementRepository extends MongoRepository<FollowUpAppointment,String >
{

}
