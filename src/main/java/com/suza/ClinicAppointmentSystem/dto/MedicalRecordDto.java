package com.suza.ClinicAppointmentSystem.dto;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class MedicalRecordDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    private String diagnosis;

    private String treatment;

    private String prescription;

    private String notes;

    private LocalDate visitDate;

    private Long patientId;

    private Long doctorId;

    private Long appointmentId;
}
