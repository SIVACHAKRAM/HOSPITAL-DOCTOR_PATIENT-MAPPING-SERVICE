package com.example.codingtest_4.models;

import com.example.codingtest_4.enums.AdmissionStatus;
import com.example.codingtest_4.enums.BedType;
import com.example.codingtest_4.enums.ConditionSeverity;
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
@Document(collection = "Admissions")
public class Admission
{
    @Id
    private String id;
    private String admissionId;
    private String patientId;
    private String departmentId;
    private String bedId;
    private BedType bedType;
    private ConditionSeverity conditionSeverity;
    private AdmissionStatus status;
    private String allocatedBedId;
    private boolean active = true;
}
