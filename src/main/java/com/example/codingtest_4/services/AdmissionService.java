package com.example.codingtest_4.services;

import com.example.codingtest_4.enums.AdmissionStatus;
import com.example.codingtest_4.enums.BedType;
import com.example.codingtest_4.enums.ConditionSeverity;
import com.example.codingtest_4.exceptions.*;
import com.example.codingtest_4.models.*;
import com.example.codingtest_4.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdmissionService
{
    @Autowired
    AdmissionRepository admissionRepository;

    @Autowired
    PatientRepository patientRepository;
    @Autowired
    PatientService patientService;

    @Autowired
    BedRepository bedRepository;
    @Autowired
    BedService bedService;

    @Autowired
    DepartmentRepository departmentRepository;
    @Autowired
    DepartmentService departmentService;

    @Autowired
    WaitingQueueEntryRepository waitingQueueEntryRepository;
    @Autowired
    WaitingQueueEntryService waitingQueueEntryService;

    // adding addmissions
    public Admission addAdmission(Admission admission) {
        Patient patient = patientService.getAllPatientsById(admission.getPatientId());
        Department department = departmentService.getDepartmentById(admission.getId());

        if (patient == null || !patient.isActive())
        {
            throw new PatientNotFoundException("patient is not active ");
        }
        if (department == null)
        {
            throw new DepartmentCapacityExceededException("Department does not exist");
        }
        if (admissionRepository.findAdmissionsById(String.valueOf(admission.getAdmissionId() != null))) {
            throw new DuplicateAdmissionException("Admission already exists");
        }
        if (admission.getConditionSeverity() == ConditionSeverity.CRITICAL && admission.getBedType() != BedType.ICU) {
            throw new BedTypeNotSupportedException("if critical condition give ICU bed");
        }
        Admission admission1 = new Admission();
        admission1.setPatientId(admission.getPatientId());
        admission1.setDepartmentId(admission.getDepartmentId());
        admission1.setBedType(admission.getBedType());
        admission1.setConditionSeverity(admission.getConditionSeverity());
        admission1.setAdmissionId(admission.getAdmissionId());
        admission1.setStatus(AdmissionStatus.REQUESTED);
        admission1.setBedId(admission.getBedId());

        // checking beds for admission
        Bed bed = bedService.getBedsById(admission.getBedId());
        if (bed == null)
        {
            throw new NoBedAvailableException("No beds Selected");
        }
        if (bed.getBedType().equals(bed.isOccupied()))
        {
            WaitingQueueEntry waiting = new WaitingQueueEntry();
            waiting.setDepartmentId(admission.getDepartmentId());
            waiting.setBedType(admission.getBedType());
            waiting.setCreatedAt(LocalDateTime.now());
        } else
        {
            bed.getBedType().equals(bed.isOccupied());
            admissionRepository.save(admission);
        }
        return admission;
    }

    //get all admissions by department
    public List<Admission> getByDepartmentId(String departmentId)
    {
        return admissionRepository.findAdmissionsByDepartment(departmentId);
    }

    //get By admission id
    public boolean getByAdmissionId(String admissionId)
    {
        return admissionRepository.findAdmissionsById(admissionId);
    }


}
