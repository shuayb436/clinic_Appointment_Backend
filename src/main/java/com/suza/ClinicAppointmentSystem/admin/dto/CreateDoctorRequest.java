package com.suza.ClinicAppointmentSystem.admin.dto;


import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class CreateDoctorRequest {


    // User fields

    @NotBlank(message="First name required")
    private String firstName;


    @NotBlank(message="Last name required")
    private String lastName;


    @Email(message="Invalid email")
    @NotBlank(message="Email required")
    private String email;


    @NotBlank(message="Phone required")
    private String phone;


    @NotBlank(message="Password required")
    private String password;



    // Doctor fields

    @NotBlank(message="Specialization required")
    private String specialization;


    @NotBlank(message="Qualification required")
    private String qualification;


    @NotNull(message="Experience required")
    private Integer experienceYears;


    @NotBlank(message="Room number required")
    private String roomNumber;

}