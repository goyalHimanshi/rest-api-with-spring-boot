package com.project.management.hospitalManagementsystem;

import com.project.management.hospitalManagementsystem.dto.BloodGroupCountResponseEntity;
import com.project.management.hospitalManagementsystem.entity.Patient;
import com.project.management.hospitalManagementsystem.repository.PatientRepository;
import com.project.management.hospitalManagementsystem.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatientRepository(){
        List<Patient> patientsList=patientRepository.findAll();
        System.out.println(patientsList);

//        Patient p1=new Patient();
//        patientRepository.save(p1);

    }

//@Test
//    public void testTransactionMethods(){
//       Patient newpatient  = patientService.getPatientById(1L);
//       System.out.println(newpatient);
//    Patient patient=patientRepository.findByName("seema");
//    System.out.println(patient);
//    List<Patient>patientList=patientRepository.findByBirthDateOrEmail(LocalDate.of(2079,12,9),"seem@gmail.com");
//for(Patient p:patientList){
//    System.out.println(p);
//    List<BloodGroupCountResponseEntity>bloodGroupCount=patientRepository.countBloodGroupType();
//    for(BloodGroupCountResponseEntity bloodGroup:bloodGroupCount){
//        System.out.println(bloodGroup);

//}
//
//    }

}
