package com.suza.ClinicAppointmentSystem.auth.dto;

import com.suza.ClinicAppointmentSystem.model.Role;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {

    private Long userId;

    // Patient ID, Doctor ID or Admin(User) ID
    private Long roleId;

    private String firstName;

    private String lastName;

    private String email;

    private Role role;

    private boolean active;

    private String message;

}