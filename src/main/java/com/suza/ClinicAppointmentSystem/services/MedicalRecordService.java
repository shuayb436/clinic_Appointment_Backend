package com.suza.ClinicAppointmentSystem.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.MedicalRecordDto;
import com.suza.ClinicAppointmentSystem.model.Doctor;
import com.suza.ClinicAppointmentSystem.model.MedicalRecord;
import com.suza.ClinicAppointmentSystem.model.Patient;
import com.suza.ClinicAppointmentSystem.repository.DoctorRepository;
import com.suza.ClinicAppointmentSystem.repository.MedicalRecordRepository;
import com.suza.ClinicAppointmentSystem.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    // ==========================
    // CREATE
    // ==========================

    public MedicalRecordDto createMedicalRecord(MedicalRecordDto dto) {

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        MedicalRecord medicalRecord = modelMapper.map(dto, MedicalRecord.class);

        medicalRecord.setPatient(patient);
        medicalRecord.setDoctor(doctor);

        MedicalRecord savedMedicalRecord =
                medicalRecordRepository.save(medicalRecord);

        return mapToDTO(savedMedicalRecord);
    }

    // ==========================
    // ADMIN
    // ==========================

    public List<MedicalRecordDto> getAllMedicalRecord() {

        return medicalRecordRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ==========================
    // GET BY ID
    // ==========================

    public MedicalRecordDto getMedicalRecordById(Long id) {

        MedicalRecord medicalRecord =
                medicalRecordRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Medical Record not found"));

        return mapToDTO(medicalRecord);
    }

    // ==========================
    // PATIENT
    // ==========================

    public List<MedicalRecordDto> getMedicalRecordsByPatient(Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));

        return patient.getMedicalRecords()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ==========================
    // DOCTOR
    // ==========================

    public List<MedicalRecordDto> getMedicalRecordsByDoctor(Long doctorId) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        return doctor.getMedicalRecords()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ==========================
    // UPDATE
    // ==========================

    public MedicalRecordDto editMedicalRecordById(Long id,
                                                  MedicalRecordDto dto) {

        MedicalRecord existingMedicalRecord =
                medicalRecordRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Medical Record not found"));

        // Update only non-null fields
        modelMapper.map(dto, existingMedicalRecord);

        if (dto.getPatientId() != null) {

            Patient patient = patientRepository.findById(dto.getPatientId())
                    .orElseThrow(() ->
                            new RuntimeException("Patient not found"));

            existingMedicalRecord.setPatient(patient);
        }

        if (dto.getDoctorId() != null) {

            Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                    .orElseThrow(() ->
                            new RuntimeException("Doctor not found"));

            existingMedicalRecord.setDoctor(doctor);
        }

        MedicalRecord updatedMedicalRecord =
                medicalRecordRepository.save(existingMedicalRecord);

        return mapToDTO(updatedMedicalRecord);
    }

    // ==========================
    // DELETE
    // ==========================

    public void deleteMedicalRecordById(Long id) {

        MedicalRecord medicalRecord =
                medicalRecordRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Medical Record not found"));

        medicalRecordRepository.delete(medicalRecord);
    }

    // ==========================
    // ENTITY -> DTO
    // ==========================

    private MedicalRecordDto mapToDTO(MedicalRecord medicalRecord) {

        MedicalRecordDto dto =
                modelMapper.map(medicalRecord, MedicalRecordDto.class);

        dto.setPatientId(medicalRecord.getPatient().getId());

        dto.setDoctorId(medicalRecord.getDoctor().getId());

        return dto;
    }

}