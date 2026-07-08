package com.suza.ClinicAppointmentSystem.controller;

import org.springframework.web.bind.annotation.RestController;

import com.suza.ClinicAppointmentSystem.dto.MedicalRecordDto;
// import com.suza.ClinicAppointmentSystem.services.medicalRecordService;
import com.suza.ClinicAppointmentSystem.services.MedicalRecordService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping("/api/v1/medicalRecord")
@RequiredArgsConstructor
public class MedicalRecordController {
    
    private final MedicalRecordService medicalRecordService;

    @PostMapping()
    public MedicalRecordDto createMedicalRecord(@RequestBody MedicalRecordDto dto) {
       
        return medicalRecordService.createMedicalRecord(dto);
    }

    @GetMapping()
    public List<MedicalRecordDto> getAllMedicalRecord() {
        return medicalRecordService.getAllMedicalRecord();
    }

    @GetMapping("/{id}")
    public MedicalRecordDto getMedicalRecordById(@PathVariable Long id){
        return medicalRecordService.getMedicalRecordById(id);
    }
    @PutMapping("/{id}")
    public MedicalRecordDto editMedicalRecordById(@PathVariable Long id, @RequestBody MedicalRecordDto dto) {    
        return medicalRecordService.editMedicalRecordById(id,dto);
    }

    @DeleteMapping("/{id}")
    public String deleteMedicalRecordById(@PathVariable Long id){
        medicalRecordService.deleteMedicalRecordById(id);
        return "MedicalRecord Deleted Succssfully";
    }
    
    
    
}
