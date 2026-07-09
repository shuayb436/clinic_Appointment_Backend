package com.suza.ClinicAppointmentSystem.services;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.AppointmentDto;
import com.suza.ClinicAppointmentSystem.enums.AppointmentStatus;
import com.suza.ClinicAppointmentSystem.model.Appointment;
import com.suza.ClinicAppointmentSystem.model.Doctor;
import com.suza.ClinicAppointmentSystem.model.Patient;
import com.suza.ClinicAppointmentSystem.repository.AppointmentRepository;
import com.suza.ClinicAppointmentSystem.repository.DoctorRepository;
import com.suza.ClinicAppointmentSystem.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    private final NotificationService notificationService;

    // ==========================
    // PATIENT
    // ==========================

    // Book Appointment(2. Appointment Validation Rules:
    // Rule 1: Patient cannot book past datesRule
    // 2: Doctor cannot have two appointments same time)
    public AppointmentDto bookAppointment(AppointmentDto dto) {

        // Check date
        if (dto.getAppointmentDate()
                .isBefore(LocalDate.now())) {

            throw new RuntimeException(
                    "Cannot book appointment in the past");
        }

        // Check doctor availability

        boolean exists = appointmentRepository
                .existsByDoctorIdAndAppointmentDateAndAppointmentTime(
                        dto.getDoctorId(),
                        dto.getAppointmentDate(),
                        dto.getAppointmentTime());

        if (exists) {

            throw new RuntimeException(
                    "Doctor already has appointment at this time");

        }

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        Appointment appointment = modelMapper.map(dto, Appointment.class);

        appointment.setPatient(patient);

        appointment.setDoctor(doctor);

        // default status
        appointment.setAppointmentStatus(
                AppointmentStatus.PENDING);

        Appointment saved = appointmentRepository.save(appointment);

        return mapToDto(saved);

    }

    // View patient's appointments
    public List<AppointmentDto> getAppointmentsByPatient(Long patientId) {

        return appointmentRepository.findByPatientId(patientId)
                .stream()
                .map(appoint -> mapToDto(appoint))
                .collect(Collectors.toList());
    }

    // Cancel appointment
    public AppointmentDto cancelAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

        if (appointment.getAppointmentStatus() != AppointmentStatus.PENDING) {
            throw new IllegalStateException("Only pending appointments can be cancelled.");
        }

        appointment.setAppointmentStatus(AppointmentStatus.CANCELLED);

        Appointment updated = appointmentRepository.save(appointment);

        notificationService.sendNotification(

                appointment.getDoctor().getUser(),

                "Patient cancelled an appointment"

        );

        return mapToDto(updated);
    }

    // ==========================
    // DOCTOR
    // ==========================

    // View doctor's appointments
    public List<AppointmentDto> getAppointmentsByDoctor(Long doctorId) {

        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(appoint -> mapToDto(appoint))
                .collect(Collectors.toList());
    }

    // Approve appointment
    public AppointmentDto approveAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

        if (appointment.getAppointmentStatus() != AppointmentStatus.PENDING) {

            throw new IllegalStateException(
                    "Only pending appointment can be approved");

        }

        appointment.setAppointmentStatus(
                AppointmentStatus.APPROVED);

        Appointment saved = appointmentRepository.save(appointment);

        // notify patient
        notificationService.sendNotification(

                appointment.getPatient().getUser(),

                "Your appointment was approved"

        );

        return mapToDto(saved);

    }

    // Reject appointment
    public AppointmentDto rejectAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

        if (appointment.getAppointmentStatus() != AppointmentStatus.PENDING) {

            throw new IllegalStateException(
                    "Only pending appointment can be rejected");

        }

        appointment.setAppointmentStatus(
                AppointmentStatus.REJECTED);

        Appointment saved = appointmentRepository.save(appointment);

        notificationService.sendNotification(

                appointment.getPatient().getUser(),

                "Your appointment was rejected"

        );

        return mapToDto(saved);

    }

    // Complete appointment
    public AppointmentDto completeAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

        if (appointment.getAppointmentStatus() != AppointmentStatus.APPROVED) {
            throw new IllegalStateException("Only approved appointments can be completed.");
        }

        appointment.setAppointmentStatus(AppointmentStatus.COMPLETED);

        Appointment saved = appointmentRepository.save(appointment);

        notificationService.sendNotification(

                appointment.getPatient().getUser(),

                "Your appointment has been completed"

        );

        return mapToDto(saved);
    }

    // ==========================
    // SHARED
    // ==========================

    public AppointmentDto getAppointmentById(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

        return mapToDto(appointment);
    }

    // ==========================
    // ADMIN
    // ==========================

    public List<AppointmentDto> getAllAppointments() {

        return appointmentRepository.findAll()
                .stream()
                .map(appoint -> mapToDto(appoint))
                .collect(Collectors.toList());
    }

    public void deleteAppointment(Long id) {

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Appointment not found"));

        appointmentRepository.delete(appointment);
    }

    // ==========================
    // ENTITY -> DTO
    // ==========================

    private AppointmentDto mapToDto(Appointment appointment) {

        AppointmentDto dto = modelMapper.map(appointment, AppointmentDto.class);

        if (appointment.getPatient() != null) {

            dto.setPatientId(
                    appointment.getPatient().getId());

        }
        // or
        // dto.setPatientId(appointment.getPatient().getId()); -> this can throw an
        // error if patient or doctor is null:, with if (appointment.getPatient() != null){},
        // (This avoids NullPointerException.) we check if patient or doctor is
        // null before getting the id, so it will not throw an error

        if (appointment.getDoctor() != null) {

            dto.setDoctorId(
                    appointment.getDoctor().getId());

        }

        return dto;

    }

}