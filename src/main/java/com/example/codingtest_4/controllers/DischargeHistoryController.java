package com.example.codingtest_4.controllers;

import com.example.codingtest_4.models.DischargeHistory;
import com.example.codingtest_4.models.Doctor;
import com.example.codingtest_4.services.DischargeHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dischargeHistory")
public class DischargeHistoryController
{
    @Autowired
    DischargeHistoryService dischargeHistoryService;

    @GetMapping
    public List<DischargeHistory> gettingDischargeHistory()
    {
        return dischargeHistoryService.getAllHistory();
    }
}
