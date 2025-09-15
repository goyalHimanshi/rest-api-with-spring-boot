package com.project.management.hospitalManagementsystem.repository;

import com.project.management.hospitalManagementsystem.dto.BloodGroupCountResponseEntity;
import com.project.management.hospitalManagementsystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
//    Patient findByName(String name);

//    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);

//    @Query("select new com.project.management.hospitalManagementsystem.dto.BloodGroupCountResponseEntity(p.bloodGroup, "+
//            "Count(p)) from patient p group by p.bloodGroup")
//    List<BloodGroupCountResponseEntity> countBloodGroupType();
}
