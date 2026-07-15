package com.suza.ClinicAppointmentSystem.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.suza.ClinicAppointmentSystem.enums.AppointmentStatus;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "appointments")
public class Appointment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate appointmentDate;

    private LocalTime appointmentTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus appointmentStatus;

    private String reason;

    // forward r/ship or fk
    @ManyToOne // One patient can have many appointments.
    @JoinColumn(name = "patient_id") // hii column ndio foreign key inaunganish
    private Patient patient;

    @ManyToOne // One doctor can attend many appointments.
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @OneToOne(mappedBy = "appointment", cascade = CascadeType.ALL)
    private MedicalRecord medicalRecord;
}
// with baseEntity
// Now every table automatically has:
// created_at
// updated_at

// Example:
// appointments table:

// id date status created_at updated_at
// 1 2026-07-10 PENDING 2026-07-09 2026-07-09
