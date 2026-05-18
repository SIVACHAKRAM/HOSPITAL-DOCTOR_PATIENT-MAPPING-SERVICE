package com.example.codingtest_4.repositories;

import com.example.codingtest_4.models.Department;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface DepartmentRepository extends MongoRepository<Department,String>
{
    @Query("{'departmentId':?0}")
    Department findByDepartmentById(String departmentId);

    @Query("{'departmentName':?0}")
    Department findByDepartmentByName(String departmentName);
}
