package com.example.codingtest_4.controllers;

import com.example.codingtest_4.models.Admission;
import com.example.codingtest_4.services.AdmissionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admissions")
public class AdmissionController
{
    @Autowired
    AdmissionService admissionService;
    @PostMapping
    public ResponseEntity<Admission> addAdmission(@Valid @RequestBody Admission admission)
    {
        Admission admission1 = admissionService.addAdmission(admission);
        return new ResponseEntity<>(admission1, HttpStatus.CREATED);
    }

    @GetMapping("/{departmentId}")
    public List<Admission> getByDepartmentId(@PathVariable String departmentId)
    {
        return admissionService.getByDepartmentId(departmentId);
    }

    @GetMapping("/{admissionId}")
    public boolean getByAdmissionId(@PathVariable String admissionId)
    {
        return admissionService.getByAdmissionId(admissionId);
    }
}
