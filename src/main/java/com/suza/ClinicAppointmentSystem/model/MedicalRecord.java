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

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
}
