package com.project.management.hospitalManagementsystem.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Doctor

{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @Column(nullable = false,length = 100)
    private String name;

    @Column(length = 100)
    private String specialization;

     @Column(nullable = false,length = 100,unique = true)
      private String email;

     @CreationTimestamp
     @Column(updatable = false)
     private LocalDateTime createdAt;


     @ManyToMany(mappedBy = "doctors")
    private Set<Department> departments=new HashSet<>();

@OneToMany(mappedBy = "doctor")
    private List<Appointment> appointmentList=new ArrayList<>();

}
