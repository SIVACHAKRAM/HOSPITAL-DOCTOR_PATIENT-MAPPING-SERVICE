package com.example.codingtest_4.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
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
@Document(collection = "Patients")
public class Patient
{
    @Id
    private String id;
    @NotBlank
    @NotEmpty
    private String patientName;
    private int age;
    private String village;
    private String phoneNumber;
    private boolean active = true;

    public Patient(String number, String s, boolean b) {
    }
}
