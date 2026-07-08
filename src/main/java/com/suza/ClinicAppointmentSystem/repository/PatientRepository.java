package com.suza.ClinicAppointmentSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suza.ClinicAppointmentSystem.model.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long>{

    
} 
