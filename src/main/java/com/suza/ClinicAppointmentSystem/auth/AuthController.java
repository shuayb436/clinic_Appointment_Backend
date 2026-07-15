package com.suza.ClinicAppointmentSystem.auth;


import org.springframework.web.bind.annotation.*;

import com.suza.ClinicAppointmentSystem.auth.dto.LoginRequest;
import com.suza.ClinicAppointmentSystem.auth.dto.LoginResponse;
// import com.suza.ClinicAppointmentSystem.auth.dto.LoginRequest;
import com.suza.ClinicAppointmentSystem.auth.dto.RegisterPatientRequest;
// import com.suza.ClinicAppointmentSystem.auth.dto.RegisterRequest;
import com.suza.ClinicAppointmentSystem.auth.dto.RegisterResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
// @CrossOrigin(origins = "http://localhost:5173")
@CrossOrigin("*")
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AuthService authService;

    //analeta register form
    @PostMapping("/register-patient")
    public RegisterResponse registerPatient(@Valid @RequestBody RegisterPatientRequest  request){
        return authService.registerPatient(request);
    }

    
    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }
    
}

// @Valid does not validate inside the DTO by itself. 
// It tells Spring:
// "Before calling this controller method, check the validation rules 
// written inside this DTO. If there is an error, stop and return a
//  validation error."


// const response = await axios.post("/api/v1/auth/login", data);

// if (response.data.role === "ADMIN") {
//     navigate("/admin/dashboard");
// } else if (response.data.role === "DOCTOR") {
//     navigate("/doctor/dashboard");
// } else {
//     navigate("/patient/dashboard");
// }