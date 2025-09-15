package com.project.management.hospitalManagementsystem.service;

import com.project.management.hospitalManagementsystem.entity.Appointment;
import com.project.management.hospitalManagementsystem.entity.Doctor;
import com.project.management.hospitalManagementsystem.entity.Patient;
import com.project.management.hospitalManagementsystem.repository.AppointmentRepository;
import com.project.management.hospitalManagementsystem.repository.DoctorRepository;
import com.project.management.hospitalManagementsystem.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    @Autowired
    private final AppointmentRepository appointmentRepository;
    @Autowired
    private  final DoctorRepository doctorRepository;
    @Autowired
    private  final PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment,Long doctorId,Long PatientId){
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();
        Patient patient=patientRepository.findById(PatientId).orElseThrow();

        if(appointment.getId()!=null)
        {
            throw new IllegalArgumentException("Appointment already  exists which is not good ");
        }
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        patient.getAppointments().add(appointment);

        return appointmentRepository.save(appointment);
    }
    @Transactional
    public Appointment reassignAppointmentToAnotherDoctor(Long appointmentId,Long doctorId){
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();
        Appointment appointment=appointmentRepository.findById(appointmentId).orElseThrow();
        appointment.setDoctor(doctor);
        doctor.getAppointmentList().add(appointment);
        return appointment;

    }
}
