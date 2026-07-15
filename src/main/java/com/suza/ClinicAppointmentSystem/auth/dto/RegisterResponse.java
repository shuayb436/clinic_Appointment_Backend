package com.suza.ClinicAppointmentSystem.auth.dto;

import com.suza.ClinicAppointmentSystem.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor //parameterized constructor
public class RegisterResponse {

    private Long userId;

    private String firstName;

    private String email;

    private Role role;

    private String message;

    // public RegisterResponse(Long userId, String firstName, String email, Role role, String message) {
    //     this.userId = userId;
    //     this.firstName = firstName;
    //     this.email = email;
    //     this.role = role;
    //     this.message = message;
    // }

    
}