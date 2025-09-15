package com.project.management.hospitalManagementsystem.repository;

import com.project.management.hospitalManagementsystem.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}