package com.suza.ClinicAppointmentSystem.auth;

import java.time.LocalDate;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.auth.dto.LoginRequest;
import com.suza.ClinicAppointmentSystem.auth.dto.LoginResponse;
import com.suza.ClinicAppointmentSystem.auth.dto.RegisterPatientRequest;
import com.suza.ClinicAppointmentSystem.auth.dto.RegisterResponse;
import com.suza.ClinicAppointmentSystem.model.Doctor;
import com.suza.ClinicAppointmentSystem.model.Patient;
import com.suza.ClinicAppointmentSystem.model.Role;
import com.suza.ClinicAppointmentSystem.model.User;
import com.suza.ClinicAppointmentSystem.repository.DoctorRepository;
import com.suza.ClinicAppointmentSystem.repository.PatientRepository;
import com.suza.ClinicAppointmentSystem.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final PatientRepository patientRepository;

    private final PasswordEncoder passwordEncoder;

    private final DoctorRepository doctorRepository;

    // private final AdminRepository adminRepository;

    public RegisterResponse registerPatient(RegisterPatientRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        // create user
        User user = new User();

        user.setFirstName(request.getFirstName());

        user.setLastName(request.getLastName());

        user.setEmail(request.getEmail());

        user.setPhone(request.getPhone());

        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        user.setRole(Role.PATIENT);

        user.setActive(true);

        User savedUser = userRepository.save(user);

        // create patient profile

        Patient patient = new Patient();

        patient.setGender(request.getGender());

        patient.setDateOfBirth(request.getDateOfBirth());

        patient.setAddress(request.getAddress());

        patient.setBloodGroup(request.getBloodGroup());

        patient.setRegistrationDate(LocalDate.now());

        patient.setUser(savedUser);

        patientRepository.save(patient);

        RegisterResponse regRes = new RegisterResponse(
                savedUser.getId(),
                savedUser.getFirstName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                "Patient registered successfully");
        return regRes;

    }

    public LoginResponse login(LoginRequest request) {

        // Find user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        // Check password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        // Check if account is active
        if (!user.isActive()) {
            throw new RuntimeException("Account is inactive");
        }

        Long roleId;

        // If logged in user is a patient
        if (user.getRole() == Role.PATIENT) {

            Patient patient = patientRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new RuntimeException("Patient profile not found"));

            roleId = patient.getId();

        }
        // If logged in user is a doctor
        else if (user.getRole() == Role.DOCTOR) {

            Doctor doctor = doctorRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new RuntimeException("Doctor profile not found"));

            roleId = doctor.getId();

        }
        // If logged in user is an admin
        else {

            // Admin ID is the same as User ID
            roleId = user.getId();
        }

        // Return login response
        return new LoginResponse(
                user.getId(), // User ID
                roleId, // Patient ID / Doctor ID / Admin ID
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole(),
                user.isActive(),
                "Login successful");
    }

}
// register patients
// {
// "firstName": "Amina",
// "lastName": "Suleiman",
// "email": "amina.suleiman@gmail.com",
// "phone": "0712345678",
// "password": "Amina@123",
// "gender": "Female",
// "dateOfBirth": "1998-05-14",
// "address": "Stone Town, Zanzibar",
// "bloodGroup": "A+"
// }
// {
// "firstName": "Salim",
// "lastName": "Juma",
// "email": "salim.juma@gmail.com",
// "phone": "0789456123",
// "password": "Salim@123",
// "gender": "Male",
// "dateOfBirth": "1993-11-07",
// "address": "Chukwani, Zanzibar",
// "bloodGroup": "B+"
// }
// {
// "firstName": "Fatma",
// "lastName": "Ali",
// "email": "fatma.ali@gmail.com",
// "phone": "0778123456",
// "password": "Fatma@123",
// "gender": "Female",
// "dateOfBirth": "2000-03-21",
// "address": "Mwera, Zanzibar",
// "bloodGroup": "O-"
// }