package com.example.codingtest_4.repositories;

import com.example.codingtest_4.models.DischargeHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DischargeHistoryRepository extends MongoRepository<DischargeHistory,String >
{

}
