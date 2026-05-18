package com.example.codingtest_4.services;

import com.example.codingtest_4.exceptions.PatientNotFoundException;
import com.example.codingtest_4.models.Patient;
import com.example.codingtest_4.repositories.PatientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
class PatientServiceTest
{
    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientService patientService;

    @Test
    void testAddPatient_success()
    {
        Patient p = new Patient("101","Siva",22,"gollaprolu","6309479746",true);
        Mockito.when(patientRepository.save(p)).thenReturn(p);

        Patient result = patientService.addPatient(p);

        assertEquals("Siva",result.getPatientName());
        Mockito.verify(patientRepository.save(p));
    }

    @Test
    void testAddPatient_emptyName_throwsException()
    {
        Patient p = new Patient("101","",true);
        assertThrows(PatientNotFoundException.class,()->patientService.addPatient(p));
    }

    @Test
    void testAddPatient_notActive_throwsException()
    {
        Patient p = new Patient("101,","Siva",false);
        assertThrows(PatientNotFoundException.class,()->patientService.addPatient(p));
    }

}