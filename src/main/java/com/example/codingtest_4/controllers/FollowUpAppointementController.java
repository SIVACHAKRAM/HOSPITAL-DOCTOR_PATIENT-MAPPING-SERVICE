package com.example.codingtest_4.controllers;

import com.example.codingtest_4.models.DischargeHistory;
import com.example.codingtest_4.models.FollowUpAppointment;
import com.example.codingtest_4.repositories.FollowUpAppointementRepository;
import com.example.codingtest_4.services.FollowUpAppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/followUpAppointments")
public class FollowUpAppointementController
{
    @Autowired
    FollowUpAppointmentService followUpAppointmentService;

    @GetMapping
    public List<FollowUpAppointment> gettingAllFollowUps()
    {
        return followUpAppointmentService.getAllFollowUps();
    }
}
