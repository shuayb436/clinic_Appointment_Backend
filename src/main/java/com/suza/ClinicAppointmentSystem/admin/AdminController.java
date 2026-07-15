package com.suza.ClinicAppointmentSystem.admin;


import org.springframework.web.bind.annotation.*;

import com.suza.ClinicAppointmentSystem.admin.dto.CreateAdminRequest;
import com.suza.ClinicAppointmentSystem.admin.dto.CreateDoctorRequest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@CrossOrigin(origins = "http://localhost:5173") 
@RequestMapping("/api/v1/admin")//endpoint ndio sawa saw na api
@RequiredArgsConstructor
public class AdminController {


    private final AdminService adminService;

    // ADMIN creates doctor
    @PostMapping("/create-doctor")
    public String createDoctor(@Valid @RequestBody CreateDoctorRequest  request){

        return adminService.createDoctor(request);

    }



    // ADMIN creates admin
    @PostMapping("/create-admin")
    public String createAdmin(@Valid @RequestBody CreateAdminRequest  request){

        return adminService.createAdmin(request);

    }


}