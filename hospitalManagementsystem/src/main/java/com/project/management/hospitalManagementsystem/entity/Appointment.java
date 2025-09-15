package com.project.management.hospitalManagementsystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason;

    private String status;

    @ManyToOne
    @ToString.Exclude
    @JoinColumn(nullable = false,name="patient_id") //owning side
    private Patient patient;


    @ManyToOne
    @ToString.Exclude
    @JoinColumn(nullable = false,name="doctor_id")  //owning side
    private Doctor doctor;




}
