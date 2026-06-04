package com.learningJPA.hospitalManagement.service;

import com.learningJPA.hospitalManagement.entity.Appointment;
import com.learningJPA.hospitalManagement.entity.Doctor;
import com.learningJPA.hospitalManagement.entity.Patient;
import com.learningJPA.hospitalManagement.repository.AppointmentRepository;
import com.learningJPA.hospitalManagement.repository.DoctorRepository;
import com.learningJPA.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.print.Doc;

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

        if(appointment.getId() != null) throw new IllegalArgumentException("appointment should not have present!");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment); //to maintain consistency.

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); //this will automatically call the update.

        doctor.getAppointments().add(appointment); //just for bidirectional consistency.

        return appointment;
    }
}
