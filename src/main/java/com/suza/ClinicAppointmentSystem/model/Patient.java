package com.suza.ClinicAppointmentSystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "patients")
public class Patient extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String gender;

    private LocalDate dateOfBirth;

    private String address;

    private String bloodGroup;

    private LocalDate registrationDate;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // One patient can have many appointments
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Appointment> appointments = new ArrayList<>();



    // One patient can have many medical records
    @OneToMany(mappedBy = "patient")
    private List<MedicalRecord> medicalRecords = new ArrayList<>();
}
