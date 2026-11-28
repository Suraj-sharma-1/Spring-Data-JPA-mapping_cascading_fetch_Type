package com.codingshuttle.hospitalManagement.service;


import com.codingshuttle.hospitalManagement.entity.Insurance;
import com.codingshuttle.hospitalManagement.entity.Patient;
import com.codingshuttle.hospitalManagement.repository.InsuranceRepository;
import com.codingshuttle.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private  final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
   public Patient assignInsuranceToPatient(Insurance insurance,Long patientId){
       Patient patient = patientRepository.findById(patientId)
               .orElseThrow(()-> new EntityNotFoundException("Patient not found with id"+patientId));


       patient.setInsurance(insurance);
       insurance.setPatient(patient); // bidirectional consistancy maintainence

        //insuranceRepository.save(insurance);
       return patient;
   }

   @Transactional
   public Patient disasociateInsurancefromPatient(Long patientId){

       Patient patient = patientRepository.findById(patientId)
               .orElseThrow(()-> new EntityNotFoundException("Patient not found with id"+patientId));
       patient.setInsurance(null);
       return patient;
   }
}
