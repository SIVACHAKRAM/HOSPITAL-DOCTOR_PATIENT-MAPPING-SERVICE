package com.example.codingtest_4.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Doctors")
public class Doctor
{
    @Id
    private String id;
    private String doctorName;
    private String hospitalName;
    private String doctorDepartment;
    private String doctorSpecialistIn;
    private boolean active = true;
}
