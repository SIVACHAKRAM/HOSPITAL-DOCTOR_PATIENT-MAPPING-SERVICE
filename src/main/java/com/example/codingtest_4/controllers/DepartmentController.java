package com.example.codingtest_4.controllers;

import com.example.codingtest_4.models.Department;
import com.example.codingtest_4.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController
{
        @Autowired
        private DepartmentService departmentService;

        @PostMapping
        public ResponseEntity<String> addDepartment(@Valid @RequestBody Department department)
        {
            DepartmentService.addDepartment(department);
            return new ResponseEntity<>("department added", HttpStatus.CREATED);
        }

        @GetMapping("/{departmentId}")
        public ResponseEntity<Department> getDepartmentById(@PathVariable String departmentId )
        {
            Department department = departmentService.getDepartmentById(departmentId);
            return new ResponseEntity<>(department,HttpStatus.CREATED);
        }

    @GetMapping("/{departmentName}")
    public ResponseEntity<Department> getDepartmentByName(@PathVariable String departmentName )
    {
        Department department = departmentService.getDepartmentByName(departmentName);
        return new ResponseEntity<>(department,HttpStatus.CREATED);
    }
    }
