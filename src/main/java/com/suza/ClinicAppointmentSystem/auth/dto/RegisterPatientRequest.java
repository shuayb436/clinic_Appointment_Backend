package com.suza.ClinicAppointmentSystem.auth.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class RegisterPatientRequest {


    // User fields

    @NotBlank(message = "First name is required")
    private String firstName;


    @NotBlank(message = "Last name is required")
    private String lastName;


    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
    private String email;


    // @NotBlank(message = "Phone is required")
    // private String phone;
    @NotBlank(message = "Phone number is required")
    @Size(min = 10, max = 10, message = "Phone number must contain exactly 10 digits")
    private String phone;


    @NotBlank(message = "Password is required")
    @Size(min = 8,message = "Password must contain at least 8 characters")
    private String password;



    // Patient fields

    @NotBlank(message = "Gender is required")
    private String gender;


    @NotNull(message = "Date of birth is required")
    private LocalDate dateOfBirth;


    private String address;


    private String bloodGroup;

    
}


