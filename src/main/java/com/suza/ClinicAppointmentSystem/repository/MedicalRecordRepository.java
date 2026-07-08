package com.suza.ClinicAppointmentSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suza.ClinicAppointmentSystem.model.MedicalRecord;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,Long> {

    
}
