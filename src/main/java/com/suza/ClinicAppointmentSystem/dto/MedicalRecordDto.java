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

    private Long patientId;//nani unamuandikia mdrecord mgonjwa

    private Long doctorId;//kwa doctor gn

    private Long appointmentId;//apt gn 
}
