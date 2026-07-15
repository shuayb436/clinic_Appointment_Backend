package com.suza.ClinicAppointmentSystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.suza.ClinicAppointmentSystem.dto.MedicalRecordDto;
import com.suza.ClinicAppointmentSystem.services.MedicalRecordService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/v1/medical-record")
@RequiredArgsConstructor
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    // ==========================
    // DOCTOR
    // ==========================

    // Create Medical Record
    @PostMapping
    public MedicalRecordDto createMedicalRecord(@RequestBody MedicalRecordDto dto) {
        return medicalRecordService.createMedicalRecord(dto);
    }

    // Update Medical Record
    @PutMapping("/{id}")
    public MedicalRecordDto updateMedicalRecord(
            @PathVariable Long id,
            @RequestBody MedicalRecordDto dto) {

        return medicalRecordService.editMedicalRecordById(id, dto);
    }

    // Doctor views one Medical Record
    @GetMapping("/{id}")
    public MedicalRecordDto getMedicalRecordById(@PathVariable Long id) {
        return medicalRecordService.getMedicalRecordById(id);
    }

    // Doctor views all records created by him
    @GetMapping("/doctor/{doctorId}")
    public List<MedicalRecordDto> getMedicalRecordsByDoctor(
            @PathVariable Long doctorId) {

        return medicalRecordService.getMedicalRecordsByDoctor(doctorId);
    }

    // ==========================
    // PATIENT
    // ==========================

    // Patient views all his/her records
    @GetMapping("/patient/{patientId}")
    public List<MedicalRecordDto> getMedicalRecordsByPatient(
            @PathVariable Long patientId) {

        return medicalRecordService.getMedicalRecordsByPatient(patientId);
    }

    // ==========================
    // ADMIN
    // ==========================

    // View all Medical Records
    @GetMapping
    public List<MedicalRecordDto> getAllMedicalRecords() {
        return medicalRecordService.getAllMedicalRecord();
    }

    // Delete Medical Record
    @DeleteMapping("/{id}")
    public String deleteMedicalRecord(@PathVariable Long id) {

        medicalRecordService.deleteMedicalRecordById(id);

        return "Medical Record deleted successfully";
    }

}