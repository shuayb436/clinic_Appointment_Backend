package com.suza.ClinicAppointmentSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suza.ClinicAppointmentSystem.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {

    
} 
