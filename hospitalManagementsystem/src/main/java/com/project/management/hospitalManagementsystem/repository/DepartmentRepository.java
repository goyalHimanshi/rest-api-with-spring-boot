package com.project.management.hospitalManagementsystem.repository;

import com.project.management.hospitalManagementsystem.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;


public interface DepartmentRepository extends JpaRepository<Department, Long> {
}