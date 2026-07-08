package com.suza.ClinicAppointmentSystem.auth.dto;

import com.suza.ClinicAppointmentSystem.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterResponse {

    private Long userId;

    private String firstName;

    private String email;

    private Role role;

    private String message;
}