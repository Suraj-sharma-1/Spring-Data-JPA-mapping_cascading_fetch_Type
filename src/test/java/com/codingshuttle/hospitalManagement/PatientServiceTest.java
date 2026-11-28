package com.codingshuttle.hospitalManagement;


import com.codingshuttle.hospitalManagement.dto.BloodGroupStats;
import com.codingshuttle.hospitalManagement.dto.CPatientInfo;
import com.codingshuttle.hospitalManagement.dto.IPatientInfo;
import com.codingshuttle.hospitalManagement.entity.Patient;
import com.codingshuttle.hospitalManagement.repository.PatientRepository;
import com.codingshuttle.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {
 // Added this in lec3.5 projection in Spring Data JPA
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;
    @Test
    public void testPatient(){
       // List<Patient> patients = patientRepository.findAll();
//        List<IPatientInfo> patients = patientRepository.getAllPatientsInfo();
//        for (IPatientInfo patient : patients){
//            System.out.println(patient);
//        }


//        List<CPatientInfo> patients = patientRepository.getAllPatientsInfoConcrete();
//        for (CPatientInfo patient : patients){
//            System.out.println(patient);
//        }



//        List<BloodGroupStats> patients = patientRepository.getBloodGroupStats();
//        for (var patient : patients){
//            System.out.println(patient);
//        }


//        int rowsAffected = patientRepository.updatePatientNameWithId("Suraj Sharma", 1L);
//        System.out.println(rowsAffected);

//        Patient patient = new Patient();
//        patientRepository.save(patient);


        patientService.testPatientTransaction();

    }

}
