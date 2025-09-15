package com.project.management.hospitalManagementsystem.repository;

import com.project.management.hospitalManagementsystem.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}