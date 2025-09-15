package com.project.management.hospitalManagementsystem.repository;

import com.project.management.hospitalManagementsystem.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}