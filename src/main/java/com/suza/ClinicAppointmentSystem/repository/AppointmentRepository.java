package com.suza.ClinicAppointmentSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suza.ClinicAppointmentSystem.model.Appointment;
//jpa haiendan n class ianendan n interface jpa ni jacarta percistance aweze ku enteract n database
public interface AppointmentRepository extends JpaRepository<Appointment,Long>{

    
} 
