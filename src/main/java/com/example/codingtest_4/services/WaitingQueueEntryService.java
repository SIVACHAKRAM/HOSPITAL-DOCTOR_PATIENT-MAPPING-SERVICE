package com.example.codingtest_4.services;

import com.example.codingtest_4.models.WaitingQueueEntry;
import com.example.codingtest_4.repositories.WaitingQueueEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WaitingQueueEntryService
{

    @Autowired
    WaitingQueueEntryRepository waitingQueueEntryRepository;

    //add admission
    public WaitingQueueEntry addAdmission(WaitingQueueEntry waitingQueueEntry)
    {
       return waitingQueueEntryRepository.save(waitingQueueEntry);
    }
    //getAll waitings
    public List<WaitingQueueEntry> findAll()
    {
        return waitingQueueEntryRepository.findAll();
    }
}
