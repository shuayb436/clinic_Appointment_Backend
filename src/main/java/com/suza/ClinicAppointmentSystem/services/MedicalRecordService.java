package com.suza.ClinicAppointmentSystem.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.MedicalRecordDto;
import com.suza.ClinicAppointmentSystem.repository.MedicalRecordRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {
    private final MedicalRecordRepository medicalRecordRepository;

    public MedicalRecordDto createMedicalRecord(MedicalRecordDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createMedicalRecord'");
    }

    public List<MedicalRecordDto> getAllMedicalRecord() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMedicalRecord'");
    }

    public MedicalRecordDto getMedicalRecordById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMedicalRecordById'");
    }

    public MedicalRecordDto editMedicalRecordById(Long id, MedicalRecordDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'editMedicalRecordById'");
    }

    public void deleteMedicalRecordById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteMedicalRecordById'");
    }
}
