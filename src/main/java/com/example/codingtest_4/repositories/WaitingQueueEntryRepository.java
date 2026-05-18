package com.example.codingtest_4.repositories;

import com.example.codingtest_4.models.WaitingQueueEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WaitingQueueEntryRepository extends MongoRepository<WaitingQueueEntry,String >
{

}
