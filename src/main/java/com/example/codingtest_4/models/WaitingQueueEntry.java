package com.example.codingtest_4.models;

import com.example.codingtest_4.enums.BedType;
import com.example.codingtest_4.enums.ConditionSeverity;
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
@Document(collection = "Waiting_Queues")
public class WaitingQueueEntry
{
    @Id
    private String id;
    private String patientId;
    private String departmentId;
    private BedType bedType;
    private ConditionSeverity conditionSeverity;
    private LocalDateTime createdAt;
}