package com.suza.ClinicAppointmentSystem.services;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.AppointmentDto;
import com.suza.ClinicAppointmentSystem.enums.AppointmentStatus;
import com.suza.ClinicAppointmentSystem.model.Appointment;
import com.suza.ClinicAppointmentSystem.model.Doctor;
import com.suza.ClinicAppointmentSystem.model.DoctorSchedule;
import com.suza.ClinicAppointmentSystem.model.Patient;
import com.suza.ClinicAppointmentSystem.repository.AppointmentRepository;
import com.suza.ClinicAppointmentSystem.repository.DoctorRepository;
import com.suza.ClinicAppointmentSystem.repository.DoctorScheduleRepository;
import com.suza.ClinicAppointmentSystem.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {

        private final AppointmentRepository appointmentRepository;

        private final PatientRepository patientRepository;

        private final DoctorRepository doctorRepository;

        private final DoctorScheduleRepository doctorScheduleRepository;

        private final ModelMapper modelMapper;

        private final NotificationService notificationService;

        // ==========================
        // PATIENT
        // ==========================

        // Patient books an appointment
        // Patient books an appointment
        public AppointmentDto bookAppointment(AppointmentDto dto) {

                // Prevent booking past dates
                if (dto.getAppointmentDate().isBefore(LocalDate.now())) {
                        throw new RuntimeException("Cannot book appointment in the past");
                }

                // Get the day of the selected appointment
                DayOfWeek day = dto.getAppointmentDate().getDayOfWeek();

                // Find doctor's schedule for that day
                List<DoctorSchedule> schedules = doctorScheduleRepository.findByDoctorIdAndDayOfWeek(
                                dto.getDoctorId(), day);

                // Check whether the selected time is inside doctor's working hours
                boolean available = schedules.stream()
                                .anyMatch(schedule -> !dto.getAppointmentTime().isBefore(schedule.getStartTime())
                                                &&
                                                !dto.getAppointmentTime().isAfter(schedule.getEndTime()));

                // Stop booking if doctor is unavailable
                if (!available) {
                        throw new RuntimeException("Doctor is not available at this time");
                }

                // Check whether doctor already has another appointment
                boolean exists = appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTime(
                                dto.getDoctorId(),
                                dto.getAppointmentDate(),
                                dto.getAppointmentTime());

                // Prevent double booking
                if (exists) {
                        throw new RuntimeException("Doctor already has appointment at this time");
                }

                // Find patient
                Patient patient = patientRepository.findById(dto.getPatientId())
                                .orElseThrow(() -> new RuntimeException("Patient not found"));

                // Find doctor
                Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                                .orElseThrow(() -> new RuntimeException("Doctor not found"));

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
                                "Patient cancelled an appointment");

                // Return updated appointment
                return mapToDto(updated);
        }

        // ==========================
        // DOCTOR
        // ==========================

        // Doctor views all assigned appointments
        public List<AppointmentDto> getAppointmentsByDoctor(Long doctorId) {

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
                                "Your appointment was approved");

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
                                "Your appointment was rejected");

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
                                "Your appointment has been completed");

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

        // Admin deletes appointment
        // Admin deletes an appointment
        public void deleteAppointment(Long id) {

                // Find appointment
                Appointment appointment = appointmentRepository.findById(id)
                                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

                // Delete appointment
                appointmentRepository.delete(appointment);
        }

        // ==========================
        // ENTITY TO DTO
        // ==========================

        // Convert Appointment entity to DTO
        // Convert Entity to DTO
        private AppointmentDto mapToDto(Appointment appointment) {

                // Convert common fields
                AppointmentDto dto = modelMapper.map(appointment, AppointmentDto.class);

                // Set patient id
                if (appointment.getPatient() != null) {
                        dto.setPatientId(appointment.getPatient().getId());
                }

                // Set doctor id
                if (appointment.getDoctor() != null) {
                        dto.setDoctorId(appointment.getDoctor().getId());
                }

                // Return DTO
                return dto;
        }

}