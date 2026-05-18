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
@Document(collection = "Departments")
public class Department
{
    @Id
    private String id;
    private String departmentId;
    private String departmentName;
    private int maximumPatients;
    private int maximumCriticalPatients;
    private int maximumBeds;
    private int maximumICUBeds;
}
