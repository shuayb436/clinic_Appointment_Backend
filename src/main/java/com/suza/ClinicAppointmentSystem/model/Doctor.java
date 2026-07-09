package com.suza.ClinicAppointmentSystem.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "doctors")
public class Doctor extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String specialization;

    private String qualification;

    private Integer experienceYears;

    private String roomNumber;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;// zile nyengin username email ataend kurefaa kweny hii object ya user

     // One doctor can have many appointments
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Appointment> appointments = new ArrayList<>();//hizi hujazi ni read only lzm ikajazwe appointment



    // One doctor can create many medical records
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<MedicalRecord> medicalRecords = new ArrayList<>();
}