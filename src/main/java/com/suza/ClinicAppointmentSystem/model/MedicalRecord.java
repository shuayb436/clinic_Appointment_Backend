package com.suza.ClinicAppointmentSystem.model;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "medical_records")
public class MedicalRecord extends BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String diagnosis;


    private String treatment;


    private String prescription;


    private String notes;


    private LocalDate visitDate;



    // Patient who received treatment
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;



    // Doctor who created the medical record
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;



    // The appointment that produced this medical record
    // Only COMPLETED appointments should have medical records
    @OneToOne
    @JoinColumn(name = "appointment_id", unique = true)
    private Appointment appointment;


}