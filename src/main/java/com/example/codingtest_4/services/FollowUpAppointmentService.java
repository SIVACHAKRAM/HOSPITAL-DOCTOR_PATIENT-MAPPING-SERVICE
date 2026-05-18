package com.example.codingtest_4.services;

import com.example.codingtest_4.models.FollowUpAppointment;
import com.example.codingtest_4.repositories.FollowUpAppointementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FollowUpAppointmentService
{
    @Autowired
    FollowUpAppointementRepository followUpAppointementRepository;

    //getting followUp
    public List<FollowUpAppointment> getAllFollowUps()
    {
        return followUpAppointementRepository.findAll();
    }
}
