package com.suza.ClinicAppointmentSystem.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.DoctorDto;
import com.suza.ClinicAppointmentSystem.model.Doctor;
import com.suza.ClinicAppointmentSystem.repository.DoctorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    
    private final ModelMapper modelMapper;

    public List<DoctorDto> getAllDoctors() {

        return doctorRepository.findAll()
                .stream()// Stream allows us to process every item in a list one by one.
                .map(doctor -> mapToDTO(doctor))
                .collect(Collectors.toList());// irudishe list y dto hii method
    }

    public DoctorDto getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Doctor not found"));

        return mapToDTO(doctor);
    }

    public DoctorDto editDoctorById(Long id, DoctorDto dto) {

        Doctor existingDoctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Doctor not found"));

        // SMART PART: only non-null fields will update
        modelMapper.map(dto, existingDoctor);// anazichukua data zilizo editiwa kwenye dto zilizokuja anazipelekea
                                             // kwenye existing zinafutwa zinaekwa mpya za dto

        Doctor updatedDoctor = doctorRepository.save(existingDoctor);

        return mapToDTO(updatedDoctor);
    }

    public void deleteDoctorById(Long id) {// void maanake hain retrun ctk kuona kilichofutwa

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Doctor not found"));

        doctorRepository.delete(doctor);
        // doctorRepository.deleteById(id);
    }

    // ENTITY -> DTO

    private DoctorDto mapToDTO(Doctor doctor) {

        DoctorDto dto = modelMapper.map(doctor, DoctorDto.class);

        // Get User information
        if (doctor.getUser() != null) {

            dto.setFirstName(
                    doctor.getUser().getFirstName());

            dto.setLastName(
                    doctor.getUser().getLastName());

            dto.setEmail(
                    doctor.getUser().getEmail());

            dto.setPhone(
                    doctor.getUser().getPhone());

        }

        // appointments ids

        dto.setAppointmentIds(

                doctor.getAppointments()

                        .stream()

                        .map(a -> a.getId())

                        .collect(Collectors.toList())

        );

        // medical records ids

        dto.setMedicalRecordIds(

                doctor.getMedicalRecords()

                        .stream()

                        .map(m -> m.getId())

                        .collect(Collectors.toList())

        );

        return dto;

    }

    // // ENTITY -> DTO
    // private DoctorDto mapToDTO(Doctor doctor) {
    // return modelMapper.map(doctor, DoctorDto.class);

    // }
}

// {
// "firstName": "John",
// "lastName": "Mashauri",
// "specialization": "Cardiology",
// "phone": "+255712345678",
// "email": "john.mashauri@clinic.com",
// "qualification": "MD, MSc Cardiology",
// "experienceYears": 10,
// "roomNumber": "A101"
// }
// {
// "firstName": "Amina",
// "lastName": "Salum",
// "specialization": "Pediatrics",
// "phone": "+255713456789",
// "email": "amina.salum@clinic.com",
// "qualification": "MBBS, MMed Pediatrics",
// "experienceYears": 7,
// "roomNumber": "B205"
// }
// {
// "firstName": "David",
// "lastName": "Msuya",
// "specialization": "General Surgery",
// "phone": "+255714567890",
// "email": "david.msuya@clinic.com",
// "qualification": "MD, MMed General Surgery",
// "experienceYears": 12,
// "roomNumber": "C310"
// }