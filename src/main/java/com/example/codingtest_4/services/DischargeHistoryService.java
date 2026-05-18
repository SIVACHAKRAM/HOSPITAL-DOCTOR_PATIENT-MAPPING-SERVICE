package com.example.codingtest_4.services;

import com.example.codingtest_4.models.DischargeHistory;
import com.example.codingtest_4.repositories.DischargeHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DischargeHistoryService
{
    @Autowired
    DischargeHistoryRepository dischargeHistoryRepository;

    //getting all history
    public List<DischargeHistory> getAllHistory()
    {
        return dischargeHistoryRepository.findAll();
    }
}
