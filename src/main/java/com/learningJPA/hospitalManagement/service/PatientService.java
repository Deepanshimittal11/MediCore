package com.learningJPA.hospitalManagement.service;

import com.learningJPA.hospitalManagement.entity.Patient;
import com.learningJPA.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
//    private final ModelMapper modelMapper;

    @Transactional
    public Patient getPatientById(Long id){
        Patient p1 = patientRepository.findById(id).orElseThrow();
        Patient p2 = patientRepository.findById(id).orElseThrow();

        System.out.println(p1 == p2);

//        p1.setName("Deepanshi");
//        patientRepository.save(p1);

        return p1;
    }
}
