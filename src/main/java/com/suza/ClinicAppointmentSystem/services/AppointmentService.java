package com.suza.ClinicAppointmentSystem.services;

// import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.AppointmentDto;
import com.suza.ClinicAppointmentSystem.dto.MedicalRecordDto;
import com.suza.ClinicAppointmentSystem.enums.AppointmentStatus;
import com.suza.ClinicAppointmentSystem.model.Appointment;
import com.suza.ClinicAppointmentSystem.model.Doctor;
// import com.suza.ClinicAppointmentSystem.model.DoctorSchedule;
import com.suza.ClinicAppointmentSystem.model.Patient;
import com.suza.ClinicAppointmentSystem.repository.AppointmentRepository;
import com.suza.ClinicAppointmentSystem.repository.DoctorRepository;
// import com.suza.ClinicAppointmentSystem.repository.DoctorScheduleRepository;
import com.suza.ClinicAppointmentSystem.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {

        private final AppointmentRepository appointmentRepository;

        private final PatientRepository patientRepository;

        private final DoctorRepository doctorRepository;

        // private final DoctorScheduleRepository doctorScheduleRepository;

        private final ModelMapper modelMapper;

        private final NotificationService notificationService;

        // ==========================
        // PATIENT
        // ==========================
        // Patient books an appointment
        public AppointmentDto bookAppointment(AppointmentDto dto) {

                // Prevent booking past dates
                if (dto.getAppointmentDate().isBefore(LocalDate.now())) {
                        throw new IllegalStateException("Cannot book appointment in the past");
                }

                // Prevent double booking: another patient cannot book the doctor if an APPROVED
                // appointment already exists at this time.
                boolean exists = appointmentRepository // laangalie docto huyo1 unaetak kueka kwa cku ile n kwatime hiyo
                                                       // je anapointment aliy approve yoyot
                                .existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndAppointmentStatus(
                                                dto.getDoctorId(),
                                                dto.getAppointmentDate(),
                                                dto.getAppointmentTime(),
                                                AppointmentStatus.APPROVED);

                // Prevent double booking
                if (exists) {
                        throw new IllegalStateException("Doctor already has appointment at this time");
                }

                // Find patient
                Patient patient = patientRepository.findById(dto.getPatientId())// inaenda kuangalia je rules y fk yumo
                                                                                // kweny table
                                .orElseThrow(() -> new IllegalStateException("Patient not found"));

                // Find doctor
                Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                                .orElseThrow(() -> new IllegalStateException("Doctor not found"));

                // Convert DTO to Entity
                Appointment appointment = modelMapper.map(dto, Appointment.class);

                // Link patient
                appointment.setPatient(patient);

                // Link doctor
                appointment.setDoctor(doctor);

                // Every new appointment starts as PENDING
                appointment.setAppointmentStatus(AppointmentStatus.PENDING);

                // Save appointment
                Appointment saved = appointmentRepository.save(appointment);

                // Notify doctor that a patient requested an appointment
                // Notify doctor that a new appointment request has been created
                notificationService.sendNotification(
                                doctor.getUser(),
                                "New appointment request from patient "
                                                + patient.getUser().getFirstName()
                                                + " on "
                                                + appointment.getAppointmentDate()
                                                + " at "
                                                + appointment.getAppointmentTime());
                // Return DTO
                return mapToDto(saved);
        }

        // Patient views all their appointments
        public List<AppointmentDto> getAppointmentsByPatient(Long patientId) {

                // Find appointments by patient and convert to DTO
                return appointmentRepository.findByPatientId(patientId)
                                .stream()
                                .map(this::mapToDto)
                                .collect(Collectors.toList());
        }

        // Patient cancels appointment
        public AppointmentDto cancelAppointment(Long id) {

                // Find appointment
                Appointment appointment = appointmentRepository.findById(id)
                                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

                // Only pending appointments can be cancelled
                if (appointment.getAppointmentStatus() != AppointmentStatus.PENDING) {
                        throw new IllegalStateException("Only pending appointments can be cancelled.");
                }

                // Change status
                appointment.setAppointmentStatus(AppointmentStatus.CANCELLED);

                // Save changes
                Appointment updated = appointmentRepository.save(appointment);

                // Notify doctor
                notificationService.sendNotification(
                                appointment.getDoctor().getUser(),
                                "Patient "
                                                + appointment.getPatient().getUser().getFirstName()
                                                + " cancelled appointment on "
                                                + appointment.getAppointmentDate()
                                                + " at "
                                                + appointment.getAppointmentTime());

                // Return updated appointment
                return mapToDto(updated);
        }

        // ==========================
        // DOCTOR
        // ==========================

        // Doctor views all assigned appointments
        public List<AppointmentDto> getAppointmentsByDoctor(Long doctorId) {// doctor appointment zke zote

                // Find appointments by doctor and convert to DTO
                return appointmentRepository.findByDoctorId(doctorId)
                                .stream()
                                .map(this::mapToDto)
                                .collect(Collectors.toList());
        }

        // Doctor approves appointment
        public AppointmentDto approveAppointment(Long id) {

                // Find appointment
                Appointment appointment = appointmentRepository.findById(id)
                                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

                // Only pending appointments can be approved
                if (appointment.getAppointmentStatus() != AppointmentStatus.PENDING) {
                        throw new IllegalStateException("Only pending appointment can be approved");
                }

                // Update appointment status
                appointment.setAppointmentStatus(AppointmentStatus.APPROVED);

                // Save appointment
                Appointment saved = appointmentRepository.save(appointment);

                // Notify patient
                notificationService.sendNotification(
                                appointment.getPatient().getUser(),
                                "Your appointment with Dr "
                                                + appointment.getDoctor().getUser().getFirstName()
                                                + " was approved for "
                                                + appointment.getAppointmentDate()
                                                + " at "
                                                + appointment.getAppointmentTime());

                // Return updated appointment
                return mapToDto(saved);
        }

        // Doctor rejects appointment
        public AppointmentDto rejectAppointment(Long id) {

                // Find appointment
                Appointment appointment = appointmentRepository.findById(id)
                                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

                // Only pending appointments can be rejected
                if (appointment.getAppointmentStatus() != AppointmentStatus.PENDING) {
                        throw new IllegalStateException("Only pending appointment can be rejected");
                }

                // Update appointment status
                appointment.setAppointmentStatus(AppointmentStatus.REJECTED);

                // Save appointment
                Appointment saved = appointmentRepository.save(appointment);

                // Notify patient
                notificationService.sendNotification(
                                appointment.getPatient().getUser(),
                                "Your appointment with Dr "
                                                + appointment.getDoctor().getUser().getFirstName()
                                                + " was rejected");

                // Return updated appointment
                return mapToDto(saved);
        }

        // Doctor marks appointment as completed
        public AppointmentDto completeAppointment(Long id) {

                // Find appointment
                Appointment appointment = appointmentRepository.findById(id)
                                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

                // Only approved appointments can be completed
                if (appointment.getAppointmentStatus() != AppointmentStatus.APPROVED) {
                        throw new IllegalStateException("Only approved appointments can be completed.");
                }

                // Update appointment status
                appointment.setAppointmentStatus(AppointmentStatus.COMPLETED);

                // Save appointment
                Appointment saved = appointmentRepository.save(appointment);

                // Notify patient
                notificationService.sendNotification(
                                appointment.getPatient().getUser(),
                                "Your appointment with Dr "
                                                + appointment.getDoctor().getUser().getFirstName()
                                                + " has been completed");

                // Return updated appointment
                return mapToDto(saved);
        }

        // ==========================
        // SHARED
        // ==========================

        // View single appointment
        // View one appointment
        public AppointmentDto getAppointmentById(Long id) {
                // Find appointment
                Appointment appointment = appointmentRepository.findById(id)
                                .orElseThrow(() -> new IllegalStateException("Appointment not found"));
                // Return DTO
                return mapToDto(appointment);
        }

        // ==========================
        // ADMIN
        // ==========================

        // Admin views all appointments
        // Admin views all appointments
        public List<AppointmentDto> getAllAppointments() {

                // Get all appointments and convert to DTO
                return appointmentRepository.findAll()
                                .stream()
                                .map(this::mapToDto)
                                .collect(Collectors.toList());
        }

        // Admin deletes an appointment
        public void deleteAppointment(Long id) {

                Appointment appointment = appointmentRepository.findById(id)
                                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

                // Notify patient
                notificationService.sendNotification(
                                appointment.getPatient().getUser(),
                                "Your appointment with Dr "
                                                + appointment.getDoctor().getUser().getFirstName()
                                                + " was removed by administrator");

                // Notify doctor
                notificationService.sendNotification(
                                appointment.getDoctor().getUser(),
                                "Appointment with patient "
                                                + appointment.getPatient().getUser().getFirstName()
                                                + " was removed by administrator");

                appointmentRepository.delete(appointment);
        }

        // ==========================
        // ENTITY TO DTO
        // ==========================

        // Convert Appointment entity to DTO
        // Convert Appointment Entity to AppointmentDto
        private AppointmentDto mapToDto(Appointment appointment) {

                // Map normal appointment fields
                AppointmentDto dto = modelMapper.map(
                                appointment,
                                AppointmentDto.class);

                // ==========================
                // PATIENT INFORMATION
                // ==========================

                if (appointment.getPatient() != null) {

                        // Patient table ID
                        dto.setPatientId(
                                        appointment.getPatient().getId());

                        // Patient name from User table
                        if (appointment.getPatient().getUser() != null) {

                                dto.setPatientName(
                                                appointment.getPatient()
                                                                .getUser()
                                                                .getFirstName()
                                                                + " " +
                                                                appointment.getPatient()
                                                                                .getUser()
                                                                                .getLastName());

                                // Patient User ID
                                dto.setUserId(
                                                appointment.getPatient()
                                                                .getUser()
                                                                .getId());
                        }
                }

                // ==========================
                // DOCTOR INFORMATION
                // ==========================

                if (appointment.getDoctor() != null) {

                        // Doctor table ID
                        dto.setDoctorId(
                                        appointment.getDoctor().getId());

                        // Doctor name from User table
                        if (appointment.getDoctor().getUser() != null) {

                                dto.setDoctorName(
                                                appointment.getDoctor()
                                                                .getUser()
                                                                .getFirstName()
                                                                + " " +
                                                                appointment.getDoctor()
                                                                                .getUser()
                                                                                .getLastName());
                        }

                        // Doctor specialization
                        dto.setDoctorSpecialization(
                                        appointment.getDoctor()
                                                        .getSpecialization());
                }

                // ==========================
                // MEDICAL RECORD INFORMATION
                // ==========================

                // If doctor has created a medical record for this appointment,
                // include the complete medical record details in the response.
                if (appointment.getMedicalRecord() != null) {

                        MedicalRecordDto medicalRecordDto = modelMapper.map(
                                        appointment.getMedicalRecord(),
                                        MedicalRecordDto.class);

                        dto.setMedicalRecord(medicalRecordDto);

                } else {

                        // No medical record created yet
                        dto.setMedicalRecord(null);
                }

                return dto;
        }

}

// Patient ID: 1,Doctor ID 1:
// {
// "appointmentDate": "2026-07-20",
// "appointmentTime": "09:00",
// "reason": "Routine heart check-up",
// "patientId": 1,
// "doctorId": 1
// }
// Patient ID: 1,Doctor ID 2:
// {
// "appointmentDate": "2026-07-23",
// "appointmentTime": "11:30",
// "reason": "Child health consultation",
// "patientId": 1,
// "doctorId": 2
// }
// Patient ID: 1,Doctor ID 1:
// {
// "appointmentDate": "2026-08-05",
// "appointmentTime": "14:00",
// "reason": "Follow-up cardiac examination",
// "patientId": 1,
// "doctorId": 1
// }
// TEST SAME DAY PLACING OF APPOINTMENT WHEN DOCTOR HAS ALREADY APPROVE 1
// APPOINT FOR THAT DAY
// Patient ID: 2,Doctor ID 1:
// {
// "appointmentDate": "2026-07-20",
// "appointmentTime": "09:00",
// "reason": "Chest pain and occasional shortness of breath",
// "patientId": 2,
// "doctorId": 1
// }
// Patient ID: 1,Doctor ID 2:
// {
// "appointmentDate": "2026-07-23",
// "appointmentTime": "11:30",
// "reason": "Child health consultation",
// "patientId": 1,
// "doctorId": 2
// }
// Patient ID: 1,Doctor ID 1:
// {
// "appointmentDate": "2026-08-05",
// "appointmentTime": "14:00",
// "reason": "Follow-up cardiac examination",
// "patientId": 2,
// "doctorId": 2
// }