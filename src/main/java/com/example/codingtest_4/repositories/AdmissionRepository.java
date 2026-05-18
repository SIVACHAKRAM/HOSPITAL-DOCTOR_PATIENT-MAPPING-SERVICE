package com.example.codingtest_4.repositories;

import com.example.codingtest_4.models.Admission;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface AdmissionRepository extends MongoRepository<Admission,String>
{
    @Query("{'departmentId':?0}")
    List<Admission> findAdmissionsByDepartment(String departmentId);

    @Query("{'admissionId':?0}")
    boolean findAdmissionsById(String admissionId);
}
