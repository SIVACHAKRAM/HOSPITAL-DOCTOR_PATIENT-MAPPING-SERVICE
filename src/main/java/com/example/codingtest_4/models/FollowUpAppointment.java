package com.example.codingtest_4.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "FollowUpAppointments")

public class FollowUpAppointment
{
    @Id
    private String id;
    private  String patientId;
    private String doctorId;
    private LocalDateTime appointmentTime;
}

