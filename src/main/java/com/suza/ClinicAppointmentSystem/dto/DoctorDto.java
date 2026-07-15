package com.suza.ClinicAppointmentSystem.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class DoctorDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    private String firstName;

    private String lastName;

    private String specialization;

    private String phone;

    private String email;

    private String qualification;

    private Integer experienceYears;

    private String roomNumber;

    // reverse r/ship
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private List<Long> appointmentIds;//dto tunavuta kutumia id sio class kwasababu doctor akivuta apptmnt anavuta kwa id awez kupt appntm nzima

    //dto tunaeka id
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private List<Long> medicalRecordIds;

    // @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    // private List<DoctorScheduleDto> doctorSchedules;
    
}
