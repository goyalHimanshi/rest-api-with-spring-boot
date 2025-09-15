package com.project.management.hospitalManagementsystem;

import com.project.management.hospitalManagementsystem.entity.Appointment;
import com.project.management.hospitalManagementsystem.entity.Insurance;
import com.project.management.hospitalManagementsystem.entity.Patient;
import com.project.management.hospitalManagementsystem.service.AppointmentService;
import com.project.management.hospitalManagementsystem.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;
    @Test
    public void testInsurance() {
        Insurance insurance=Insurance.builder()
                        .ValidUntil(LocalDate.of(2022,12,9))
                                .policyNumber("HDFC_1234")
                                        .provider("HDFC")
                                                .build();
        Patient patient  =insuranceService.assignPatientToInsurance(insurance,1L);
        System.out.println(patient);
        var newPatient=insuranceService.disassociatePatientToInsurance(patient.getId());
        System.out.println(newPatient);

    }
    @Test
    public void testAppointment() {
        Appointment appointment=Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,9,4,00,0))
                .reason("cancer")
                .build();
        var newAppointment=appointmentService.createNewAppointment(appointment,1L,2L);
        System.out.println(newAppointment);
        var updateAppointment=appointmentService.reassignAppointmentToAnotherDoctor(newAppointment.getId(),3L);
System.out.println(updateAppointment);
    }
}
