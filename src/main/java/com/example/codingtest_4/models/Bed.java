package com.example.codingtest_4.models;

import com.example.codingtest_4.enums.BedType;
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
@Document(collection = "Beds")
public class Bed
{
    @Id
    private String id;
    private String admissionId;
    private String departmentId;
    private BedType bedType;
    private boolean occupied;
    private String occupiedByAdmissionId;
    private boolean supportsSpecialEquipments;
}
