package com.suza.ClinicAppointmentSystem.admin;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.admin.dto.AdminResponse;
import com.suza.ClinicAppointmentSystem.admin.dto.CreateAdminRequest;
import com.suza.ClinicAppointmentSystem.admin.dto.CreateDoctorRequest;
import com.suza.ClinicAppointmentSystem.model.Doctor;
import com.suza.ClinicAppointmentSystem.model.Role;
import com.suza.ClinicAppointmentSystem.model.User;
import com.suza.ClinicAppointmentSystem.repository.DoctorRepository;
import com.suza.ClinicAppointmentSystem.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;

    private final DoctorRepository doctorRepository;

    private final PasswordEncoder passwordEncoder;

    // {
    // "firstName": "John",
    // "lastName": "Mwinyi",
    // "email": "john.mwinyi@example.com",
    // "phone": "0712345678",
    // "password": "John@123",
    // "specialization": "Cardiologist",
    // "qualification": "MD",
    // "experienceYears": 8,
    // "roomNumber": "A101"
    // }
    public String createDoctor(CreateDoctorRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();// tumetengeneza lkn field ni null
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.DOCTOR);
        user.setActive(true);

        User savedUser = userRepository.save(user);

        // Doctor profile
        Doctor doctor = new Doctor();
        doctor.setSpecialization(request.getSpecialization());
        doctor.setQualification(request.getQualification());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setRoomNumber(request.getRoomNumber());

        doctor.setUser(savedUser);// tunaset object zima lina fname email lname

        doctorRepository.save(doctor);

        return "Doctor created successfully";

    }

    // {
    // "firstName": "Shuayb",
    // "lastName": "Mohd",
    // "email": "shuayb@gmail.com",
    // "phone": "0657845601",
    // "password": "12345678"
    // }
    public String createAdmin(CreateAdminRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User admin = new User();

        admin.setFirstName(request.getFirstName());

        admin.setLastName(request.getLastName());

        admin.setEmail(request.getEmail());

        admin.setPhone(request.getPhone());

        admin.setPassword(
                passwordEncoder.encode(request.getPassword()));

        admin.setRole(Role.ADMIN);

        admin.setActive(true);

        userRepository.save(admin);

        return "Admin created successfully";

    }

    // GET ALL ADMINS
    public List<AdminResponse> getAllAdmins() {

        return userRepository.findByRole(Role.ADMIN)
                .stream()
                .map(admin -> new AdminResponse(
                        admin.getId(),
                        admin.getFirstName(),
                        admin.getLastName(),
                        admin.getEmail(),
                        admin.getPhone()))
                .toList();

    }

    public AdminResponse getAdminById(Long id) {

        User admin = userRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Admin not found"));

        if (admin.getRole() != Role.ADMIN) {
            throw new RuntimeException("User is not an admin");
        }

        return new AdminResponse(
                admin.getId(),
                admin.getFirstName(),
                admin.getLastName(),
                admin.getEmail(),
                admin.getPhone());

    }

    public AdminResponse updateAdmin(Long id, CreateAdminRequest request) {

        User admin = userRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Admin not found"));

        if (admin.getRole() != Role.ADMIN) {
            throw new RuntimeException("Not an admin account");
        }

        admin.setFirstName(request.getFirstName());

        admin.setLastName(request.getLastName());

        admin.setEmail(request.getEmail());

        admin.setPhone(request.getPhone());

        User updated = userRepository.save(admin);

        return new AdminResponse(

                updated.getId(),

                updated.getFirstName(),

                updated.getLastName(),

                updated.getEmail(),

                updated.getPhone()

        );

    }

    public String deleteAdmin(Long id) {

        User admin = userRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Admin not found"));

        if (admin.getRole() != Role.ADMIN) {

            throw new RuntimeException("User is not admin");

        }

        userRepository.delete(admin);

        return "Admin deleted successfully";

    }
}
// Admin
// {
// "firstName": "Shuayb",
// "lastName": "Mohd",
// "email": "shuayb@gmail.com",
// "phone": "0657845601",
// "password": "12345678"
// }
// {
// "firstName": "Haji",
// "lastName": "Abdulla",
// "email": "haji@gmail.com",
// "phone": "0657845602",
// "password": "12345678"
// }
// doctors
// {
// "firstName": "John",
// "lastName": "Mwinyi",
// "email": "john.mwinyi@example.com",
// "phone": "0712345678",
// "password": "John@123",
// "specialization": "Cardiologist",
// "qualification": "MD",
// "experienceYears": 8,
// "roomNumber": "A101"
// }

// {
// "firstName": "Amina",
// "lastName": "Hassan",
// "email": "amina.hassan@example.com",
// "phone": "0745123456",
// "password": "Amina@123",
// "specialization": "Pediatrician",
// "qualification": "MBBS",
// "experienceYears": 5,
// "roomNumber": "B202"
// }

// {
// "firstName": "Peter",
// "lastName": "Joseph",
// "email": "peter.joseph@example.com",
// "phone": "0765987412",
// "password": "Peter@123",
// "specialization": "Orthopedic Surgeon",
// "qualification": "MD, MS Orthopedics",
// "experienceYears": 10,
// "roomNumber": "C303"
// }

// {
// "firstName": "Neema",
// "lastName": "Mashauri",
// "email": "neema.mashauri@example.com",
// "phone": "0756789123",
// "password": "Neema@123",
// "specialization": "Dermatologist",
// "qualification": "MBChB",
// "experienceYears": 6,
// "roomNumber": "D404"
// }

// {
// "firstName": "David",
// "lastName": "Moshi",
// "email": "david.moshi@example.com",
// "phone": "0789456123",
// "password": "David@123",
// "specialization": "Neurologist",
// "qualification": "MD, Neurology",
// "experienceYears": 12,
// "roomNumber": "E505"
// }