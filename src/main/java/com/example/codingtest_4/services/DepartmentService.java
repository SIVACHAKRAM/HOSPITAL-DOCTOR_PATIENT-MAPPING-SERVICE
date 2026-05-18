package com.example.codingtest_4.services;

import com.example.codingtest_4.models.Department;
import com.example.codingtest_4.repositories.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService
{
  @Autowired
  static DepartmentRepository departmentRepository;
  @Autowired
    MongoTemplate mongoTemplate;

  //adding Departments
    public static Department addDepartment(Department department)
    {
        return departmentRepository.save(department);
    }

    //get department By id
    public Department getDepartmentById(String departmentId)
    {
        return departmentRepository.findByDepartmentById(departmentId);
    }

    //get departmentBy Name
    public Department getDepartmentByName(String departmentName)
    {
        return departmentRepository.findByDepartmentByName(departmentName);
    }
}
