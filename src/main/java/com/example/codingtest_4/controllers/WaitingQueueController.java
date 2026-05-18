package com.example.codingtest_4.controllers;

import com.example.codingtest_4.models.WaitingQueueEntry;
import com.example.codingtest_4.repositories.WaitingQueueEntryRepository;
import com.example.codingtest_4.services.WaitingQueueEntryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/waitingQueues")
public class WaitingQueueController
{
    @Autowired
    WaitingQueueEntryService waitingQueueEntryService;

    @PostMapping
    public ResponseEntity<WaitingQueueEntry> addWaitings(@Valid @RequestBody WaitingQueueEntry waitingQueueEntry)
    {
        waitingQueueEntryService.addAdmission(waitingQueueEntry);
        return new ResponseEntity<>(waitingQueueEntry, HttpStatus.CREATED);
    }

    @GetMapping
    public List<WaitingQueueEntry> findAll()
    {
        List<WaitingQueueEntry> waitingQueueEntries = waitingQueueEntryService.findAll();
        return waitingQueueEntries;
    }
}
