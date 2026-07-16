package com.suza.ClinicAppointmentSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suza.ClinicAppointmentSystem.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
    Optional<Doctor> findByUserId(Long userId);
    
} 
