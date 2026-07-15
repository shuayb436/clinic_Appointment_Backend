// package com.suza.ClinicAppointmentSystem.model;

// import java.time.DayOfWeek;
// import java.time.LocalTime;

// import jakarta.persistence.*;
// import lombok.Data;

// @Data
// @Entity
// @Table(name = "doctor_schedules")
// public class DoctorSchedule extends BaseEntity {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Enumerated(EnumType.STRING)
//     private DayOfWeek dayOfWeek;

//     private LocalTime startTime;

//     private LocalTime endTime;

//     @ManyToOne
//     @JoinColumn(name = "doctor_id")
//     private Doctor doctor;
// }