package com.suza.ClinicAppointmentSystem.controller;

import org.springframework.web.bind.annotation.RestController;

import com.suza.ClinicAppointmentSystem.dto.DoctorDto;
import com.suza.ClinicAppointmentSystem.dto.PatientDto;
import com.suza.ClinicAppointmentSystem.model.Patient;
// import com.suza.ClinicAppointmentSystem.services.patientService;
import com.suza.ClinicAppointmentSystem.services.PatientService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/api/v1/patient")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

  

    @GetMapping
    public List<PatientDto> getAllPatient() {
        return patientService.getAllPatient();
    }
    
    @GetMapping("/{id}")
    public PatientDto getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    // @PostMapping
    // public PatientDto createPatient(@RequestBody PatientDto dto) {    
    //     return patientService.createPatient(dto);
    // }

    @PutMapping("/{id}")
    public PatientDto editPatientById(@PathVariable Long id,@RequestBody PatientDto dto) {    
        return patientService.editPatientById(id,dto);
    }
    
    @DeleteMapping("/{id}")
    public String deletePatientById(@PathVariable Long id){
        patientService.deletePatientById(id);
        return "Patient deleted successfully";

    }
    
}
