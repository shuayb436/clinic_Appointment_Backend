package com.suza.ClinicAppointmentSystem.controller;

import org.springframework.web.bind.annotation.RestController;

import com.suza.ClinicAppointmentSystem.dto.DoctorDto;
// import com.suza.ClinicAppointmentSystem.services.doctorService;
import com.suza.ClinicAppointmentSystem.services.DoctorService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/v1/doctor")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

 
   @GetMapping()
   public List<DoctorDto> getAllDoctors() {
       return doctorService.getAllDoctors();
   }
   
   @GetMapping("/{id}")
   public DoctorDto getDoctorById(@PathVariable Long id) {
       return doctorService.getDoctorById(id);
   }

   @PutMapping("/{id}")
   public DoctorDto editDoctorById(@PathVariable Long id, @RequestBody DoctorDto dto) {
      return doctorService.editDoctorById(id,dto);
   }

   @DeleteMapping("/{id}")
   public String deleteDoctorById(@PathVariable Long id){
    doctorService.deleteDoctorById(id);
    return "Doctor deleted Successfully";
   }
   
   
    
}
