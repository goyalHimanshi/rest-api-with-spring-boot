package com.project.management.hospitalManagementsystem.service;

import com.project.management.hospitalManagementsystem.entity.Insurance;
import com.project.management.hospitalManagementsystem.entity.Patient;
import com.project.management.hospitalManagementsystem.repository.InsuranceRepository;
import com.project.management.hospitalManagementsystem.repository.PatientRepository;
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
    public Patient assignPatientToInsurance(Insurance insurance,Long patientId){
       Patient patient= patientRepository.
               findById(patientId).orElseThrow(
        ()->new EntityNotFoundException("Patient not found"));
       patient.setInsurance(insurance);
       insurance.setPatient(patient);
       return patient;
    }
    @Transactional
    public Patient disassociatePatientToInsurance(Long patientId){
        Patient patient= patientRepository.
                findById(patientId).orElseThrow();

patient.setInsurance(null);
return patient;
    }
}
