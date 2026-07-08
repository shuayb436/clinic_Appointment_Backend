package com.suza.ClinicAppointmentSystem.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class PatientDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    private String firstName;

    private String lastName;

    private String gender;

    private LocalDate dateOfBirth;

    private String phone;

    private String email;

    private String address;

    private String bloodGroup;

    private LocalDate registrationDate;
    
// reverse
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private List<Long> appointmentIds;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private List<Long> medicalRecordIds;

    
}
