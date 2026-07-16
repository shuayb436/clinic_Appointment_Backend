package com.suza.ClinicAppointmentSystem.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.MedicalRecordDto;
import com.suza.ClinicAppointmentSystem.enums.AppointmentStatus;
import com.suza.ClinicAppointmentSystem.model.Appointment;
import com.suza.ClinicAppointmentSystem.model.Doctor;
import com.suza.ClinicAppointmentSystem.model.MedicalRecord;
import com.suza.ClinicAppointmentSystem.model.Patient;
import com.suza.ClinicAppointmentSystem.repository.AppointmentRepository;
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

        private final AppointmentRepository appointmentRepository;

        private final ModelMapper modelMapper;

        // ==========================
        // CREATE MEDICAL RECORD
        // ==========================

        public MedicalRecordDto createMedicalRecord(MedicalRecordDto dto) {

                // Find appointment
                Appointment appointment = appointmentRepository.findById(dto.getAppointmentId())
                                .orElseThrow(() -> new RuntimeException("Appointment not found"));

                // Only completed appointments can create medical records
                if (appointment.getAppointmentStatus() != AppointmentStatus.COMPLETED) {

                        throw new RuntimeException(
                                        "Medical record can only be created for completed appointments");
                }

                // Prevent duplicate medical record
                if (appointment.getMedicalRecord() != null) {//kwa sabab 1 to 1 je haijajazwa

                        throw new RuntimeException(
                                        "Medical record already exists for this appointment");
                }

                // Get patient from appointment
                Patient patient = appointment.getPatient();

                // Get doctor from appointment
                Doctor doctor = appointment.getDoctor();

                // Convert DTO -> Entity
                MedicalRecord medicalRecord = modelMapper.map(dto, MedicalRecord.class);

                // Set relationships
                medicalRecord.setPatient(patient);

                medicalRecord.setDoctor(doctor);

                medicalRecord.setAppointment(appointment);

                MedicalRecord saved = medicalRecordRepository.save(medicalRecord);

                return mapToDTO(saved);

        }

        // ==========================
        // GET ALL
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

                MedicalRecord record = medicalRecordRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException(
                                                "Medical Record not found"));

                return mapToDTO(record);

        }

        // ==========================
        // PATIENT RECORDS
        // ==========================

        public List<MedicalRecordDto> getMedicalRecordsByPatient(Long patientId) {

                Patient patient = patientRepository.findById(patientId)
                                .orElseThrow(() -> new RuntimeException(
                                                "Patient not found"));

                return patient.getMedicalRecords()
                                .stream()
                                .map(this::mapToDTO)
                                .collect(Collectors.toList());

        }

        // ==========================
        // DOCTOR RECORDS
        // ==========================

        public List<MedicalRecordDto> getMedicalRecordsByDoctor(Long doctorId) {

                Doctor doctor = doctorRepository.findById(doctorId)
                                .orElseThrow(() -> new RuntimeException(
                                                "Doctor not found"));

                return doctor.getMedicalRecords()
                                .stream()
                                .map(this::mapToDTO)
                                .collect(Collectors.toList());

        }

        // ==========================
        // UPDATE
        // ==========================

        // ==========================
        // UPDATE
        // ==========================

        public MedicalRecordDto editMedicalRecordById(Long id, MedicalRecordDto dto) {

                // Find existing medical record
                MedicalRecord existing = medicalRecordRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException("Medical Record not found"));

                // Get the appointment linked to this medical record
                Appointment appointment = existing.getAppointment();

                if (appointment == null) {
                        throw new RuntimeException(
                                        "Medical record is not linked to any appointment");
                }

                // Only completed appointments can have edited medical records
                if (appointment.getAppointmentStatus() != AppointmentStatus.COMPLETED) {
                        throw new RuntimeException(
                                        "Medical record can only be edited for completed appointments");
                }

                // Ensure the doctor editing is the same doctor assigned
                if (dto.getDoctorId() != null &&
                                !appointment.getDoctor().getId().equals(dto.getDoctorId())) {

                        throw new RuntimeException(
                                        "Only the assigned doctor can edit this medical record");
                }

                // Update only editable fields
                existing.setDiagnosis(dto.getDiagnosis());
                existing.setTreatment(dto.getTreatment());
                existing.setPrescription(dto.getPrescription());
                existing.setNotes(dto.getNotes());
                existing.setVisitDate(dto.getVisitDate());

                MedicalRecord updated = medicalRecordRepository.save(existing);

                return mapToDTO(updated);
        }

        // ==========================
        // DELETE
        // ==========================

        public void deleteMedicalRecordById(Long id) {

                MedicalRecord record = medicalRecordRepository.findById(id)
                                .orElseThrow(() -> new RuntimeException(
                                                "Medical Record not found"));

                medicalRecordRepository.delete(record);

        }

        // ==========================
        // ENTITY -> DTO
        // ==========================

        private MedicalRecordDto mapToDTO(MedicalRecord medicalRecord) {

                MedicalRecordDto dto = modelMapper.map(
                                medicalRecord,
                                MedicalRecordDto.class);

                if (medicalRecord.getPatient() != null) {

                        dto.setPatientId(
                                        medicalRecord.getPatient().getId());

                }

                if (medicalRecord.getDoctor() != null) {

                        dto.setDoctorId(
                                        medicalRecord.getDoctor().getId());

                }

                if (medicalRecord.getAppointment() != null) {

                        dto.setAppointmentId(
                                        medicalRecord.getAppointment().getId());

                }

                return dto;

        }

}

// {
// "diagnosis": "Mild cardiac arrhythmia detected during routine examination",
// "treatment": "Lifestyle modification advice, regular heart monitoring, and
// follow-up consultation",
// "prescription": "Atenolol 50mg once daily",
// "notes": "Patient advised to reduce stress, maintain a healthy diet, exercise
// regularly, and return for follow-up after 3 months",
// "visitDate": "2026-07-20",
// "patientId": 1,
// "doctorId": 1,
// "appointmentId": 1
// }