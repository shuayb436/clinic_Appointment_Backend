package com.suza.ClinicAppointmentSystem.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.suza.ClinicAppointmentSystem.enums.AppointmentStatus;

import lombok.Data;


@Data
public class AppointmentDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;
    
    private LocalDate appointmentDate;
    
    private LocalTime appointmentTime;
    
//     This prevents users from sending:
// {
//     "appointmentStatus":"APPROVED"
// }
// during booking.
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private AppointmentStatus appointmentStatus;

    private String reason;

    // fwrd r/ship foreign key lazima zijazwe
    private Long patientId;

    private Long doctorId;
}
