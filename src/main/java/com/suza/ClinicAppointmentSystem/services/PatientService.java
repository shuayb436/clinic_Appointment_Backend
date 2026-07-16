package com.suza.ClinicAppointmentSystem.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.PatientDto;
import com.suza.ClinicAppointmentSystem.model.Patient;
import com.suza.ClinicAppointmentSystem.repository.PatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    public List<PatientDto> getAllPatient() {
        return patientRepository.findAll()
                .stream()
                .map(p -> mapToDTO(p))
                .collect(Collectors.toList());
    }

    public PatientDto getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Patient not found"));

        return mapToDTO(patient);
    }

    // public PatientDto createPatient(PatientDto dto) {
    // Patient patient = modelMapper.map(dto, Patient.class);

    // Patient savedPatient = patientRepository.save(patient);
    // return mapToDTO(savedPatient);

    // }
    public PatientDto editPatientById(Long id, PatientDto dto) {

        // Find patient
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Patient not found"));

        // ==========================
        // UPDATE USER INFORMATION
        // ==========================

        if (patient.getUser() != null) {

            if (dto.getFirstName() != null) {
                patient.getUser().setFirstName(dto.getFirstName());
            }

            if (dto.getLastName() != null) {
                patient.getUser().setLastName(dto.getLastName());
            }

            if (dto.getEmail() != null) {
                patient.getUser().setEmail(dto.getEmail());
            }

            if (dto.getPhone() != null) {
                patient.getUser().setPhone(dto.getPhone());
            }
        }

        // ==========================
        // UPDATE PATIENT INFORMATION
        // ==========================

        if (dto.getGender() != null) {
            patient.setGender(dto.getGender());
        }

        if (dto.getDateOfBirth() != null) {
            patient.setDateOfBirth(dto.getDateOfBirth());
        }

        if (dto.getAddress() != null) {
            patient.setAddress(dto.getAddress());
        }

        if (dto.getBloodGroup() != null) {
            patient.setBloodGroup(dto.getBloodGroup());
        }

        // Save changes
        Patient updatedPatient = patientRepository.save(patient);

        return mapToDTO(updatedPatient);
    }

    public void deletePatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Patient not found"));

        patientRepository.delete(patient);
    }

    // ENTITY -> DTO

    private PatientDto mapToDTO(Patient patient) {

        PatientDto dto = modelMapper.map(patient, PatientDto.class);

        // User information
        if (patient.getUser() != null) {

            dto.setFirstName(patient.getUser().getFirstName());

            dto.setLastName(patient.getUser().getLastName());

            dto.setEmail(patient.getUser().getEmail());

            dto.setPhone(patient.getUser().getPhone());

        }

        dto.setAppointmentIds(
                patient.getAppointments()
                        .stream()
                        .map(a -> a.getId())
                        .collect(Collectors.toList())

        );

        dto.setMedicalRecordIds(
                patient.getMedicalRecords()
                        .stream()
                        .map(m -> m.getId())
                        .collect(Collectors.toList())

        );

        return dto;

    }

}

// {
// "firstName": "John",
// "lastName": "Mushi",
// "gender": "Male",
// "dateOfBirth": "1995-03-15",
// "phone": "0712345678",
// "email": "john.mushi@gmail.com",
// "address": "Arusha, Tanzania",
// "bloodGroup": "O+",
// "registrationDate": "2026-07-08"
// }
// {
// "firstName": "Aisha",
// "lastName": "Mohamed",
// "gender": "Female",
// "dateOfBirth": "1998-08-22",
// "phone": "0756789123",
// "email": "aisha.mohamed@gmail.com",
// "address": "Zanzibar, Tanzania",
// "bloodGroup": "A+",
// "registrationDate": "2026-07-08"
// }
// {
// "firstName": "Peter",
// "lastName": "Joseph",
// "gender": "Male",
// "dateOfBirth": "1992-11-10",
// "phone": "0765432198",
// "email": "peter.joseph@gmail.com",
// "address": "Dodoma, Tanzania",
// "bloodGroup": "B-",
// "registrationDate": "2026-07-08"
// }
// {
// "firstName": "Neema",
// "lastName": "Kassim",
// "gender": "Female",
// "dateOfBirth": "2000-05-30",
// "phone": "0745123987",
// "email": "neema.kassim@gmail.com",
// "address": "Dar es Salaam, Tanzania",
// "bloodGroup": "AB+",
// "registrationDate": "2026-07-08"
// }
// {
// "firstName": "Fatma",
// "lastName": "Ali",
// "email": "fatma.ali@gmail.com",
// "phone": "0756123456",
// "password": "Fatma@123",
// "gender": "Female",
// "dateOfBirth": "1996-03-18",
// "address": "Mwera, Zanzibar",
// "bloodGroup": "O+"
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