package com.codingshuttle.hospitalManagement;

import com.codingshuttle.hospitalManagement.entity.Appointment;
import com.codingshuttle.hospitalManagement.entity.Insurance;
import com.codingshuttle.hospitalManagement.entity.Patient;
import com.codingshuttle.hospitalManagement.service.AppointmentService;
import com.codingshuttle.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;
    @Test
    public void testInsurance() {
        Insurance insurance = Insurance.builder().policyNumber("ICICI_1234").provider("ICICI")
                .validUntil(LocalDate.of(2030,12,12))
                .build();

        Patient patient =insuranceService.assignInsuranceToPatient(insurance,1L);
       System.out.println(patient);
       var newPatient =insuranceService.disasociateInsurancefromPatient(patient.getId());
       System.out.println(newPatient);





    }

    @Test
    public  void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,1,14,0,0))
                .reason("Cancer").build();
      var newappointment=  appointmentService.createNewAppointment(appointment,1L,2L);
      System.out.println(newappointment);

       var updateAppointment=appointmentService.reAssignAppointmentToAnotherDoctor(newappointment.getId(),3L);
    }
}
