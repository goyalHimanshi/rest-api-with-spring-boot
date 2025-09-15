package com.project.management.hospitalManagementsystem.service;

import com.project.management.hospitalManagementsystem.entity.Patient;
import com.project.management.hospitalManagementsystem.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    @Transactional
    public Patient getPatientById(Long id){
       Patient p1= patientRepository.
               findById(id).
               orElseThrow();
        Patient p2= patientRepository.
                findById(id).
                orElseThrow();
        p1.setName("tunnu");
       return p1;

    }

}
