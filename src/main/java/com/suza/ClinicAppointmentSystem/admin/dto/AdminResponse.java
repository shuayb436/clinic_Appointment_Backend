package com.suza.ClinicAppointmentSystem.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    // private Boolean active;

}