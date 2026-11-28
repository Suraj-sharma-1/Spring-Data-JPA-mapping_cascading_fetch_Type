package com.codingshuttle.hospitalManagement.service;


import com.codingshuttle.hospitalManagement.entity.Appointment;
import com.codingshuttle.hospitalManagement.entity.Doctor;
import com.codingshuttle.hospitalManagement.entity.Patient;
import com.codingshuttle.hospitalManagement.repository.AppointmentRepository;
import com.codingshuttle.hospitalManagement.repository.DoctorRepository;
import com.codingshuttle.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;


    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){
         Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
         Patient patient = patientRepository.findById(patientId).orElseThrow();
         if(appointment.getId() != null) throw new IllegalArgumentException("Appointment should not have an id");
         appointment.setPatient(patient);
         appointment.setDoctor(doctor);
         patient.getAppointments().add(appointment); // to maintain bidirectional consistency
       return  appointmentRepository.save(appointment);
    }
    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctor(doctor);  // This will automatically call the update, because it is dirty now
        doctor.getAppointments().add(appointment); // to maintain bidirectional consistency
        return appointment;
    }
}
