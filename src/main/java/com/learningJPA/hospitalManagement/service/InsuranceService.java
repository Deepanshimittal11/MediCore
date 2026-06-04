package com.learningJPA.hospitalManagement.service;

import com.learningJPA.hospitalManagement.entity.Insurance;
import com.learningJPA.hospitalManagement.entity.Patient;
import com.learningJPA.hospitalManagement.repository.InsuranceRepository;
import com.learningJPA.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id: " +patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient); //bidirectional consistency maintained.

        return patient;
    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with id: "+patientId));

        patient.setInsurance(null);
        return patient;
    }
}
