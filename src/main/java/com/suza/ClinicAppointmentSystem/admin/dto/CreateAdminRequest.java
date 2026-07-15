package com.suza.ClinicAppointmentSystem.admin.dto;


import jakarta.validation.constraints.*;
import lombok.Data;

//hii ni registration form anayo fill admin
@Data
public class CreateAdminRequest {

    @NotBlank
    private String firstName;


    @NotBlank
    private String lastName;


    @Email
    @NotBlank
    private String email;


    @NotBlank
    private String phone;


    @NotBlank
    private String password;

}