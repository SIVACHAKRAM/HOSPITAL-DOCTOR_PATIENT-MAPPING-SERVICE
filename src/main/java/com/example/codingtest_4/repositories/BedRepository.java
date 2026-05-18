package com.example.codingtest_4.repositories;

import com.example.codingtest_4.models.Bed;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface BedRepository extends MongoRepository<Bed,String >
{
    @Query("{'bedId':?0}")
    Bed findByBedId(String bedId);
}
