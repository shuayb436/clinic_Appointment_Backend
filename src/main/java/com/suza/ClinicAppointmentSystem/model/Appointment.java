package com.suza.ClinicAppointmentSystem.model;
import java.time.LocalDate;
import java.time.LocalTime;

import com.suza.ClinicAppointmentSystem.enums.AppointmentStatus;

import jakarta.persistence.*;
import lombok.Data;


@Data   
@Entity
@Table(name = "appointments")
public class Appointment {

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
    @ManyToOne  //One patient can have many appointments.
    @JoinColumn(name = "patient_id")//hii column ndio foreign key inaunganish  
    private Patient patient;

    @ManyToOne  //One doctor can attend many appointments.
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

}

