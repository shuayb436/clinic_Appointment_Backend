package com.suza.ClinicAppointmentSystem.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.suza.ClinicAppointmentSystem.model.Role;

import lombok.Data;

@Data
public class UserDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String password;

    private Role role;

    private boolean active;
    
}
