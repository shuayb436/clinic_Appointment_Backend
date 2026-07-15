// package com.suza.ClinicAppointmentSystem.controller;

// import java.util.List;

// import org.springframework.web.bind.annotation.*;

// import com.suza.ClinicAppointmentSystem.dto.DoctorScheduleDto;
// import com.suza.ClinicAppointmentSystem.services.DoctorScheduleService;

// import lombok.RequiredArgsConstructor;

// @RestController
// @RequestMapping("/api/v1/doctor-schedule")
// @RequiredArgsConstructor
// public class DoctorScheduleController {

//     private final DoctorScheduleService scheduleService;

//     @PostMapping
//     public DoctorScheduleDto createSchedule(
//             @RequestBody DoctorScheduleDto dto){

//         return scheduleService.createSchedule(dto);
//     }

//     @GetMapping
//     public List<DoctorScheduleDto> getAllSchedules(){

//         return scheduleService.getAllSchedules();
//     }

//     @GetMapping("/{id}")
//     public DoctorScheduleDto getScheduleById(
//             @PathVariable Long id){

//         return scheduleService.getScheduleById(id);
//     }

//     @GetMapping("/doctor/{doctorId}")
//     public List<DoctorScheduleDto> getSchedulesByDoctor(
//             @PathVariable Long doctorId){

//         return scheduleService.getSchedulesByDoctor(doctorId);
//     }

//     @PutMapping("/{id}")
//     public DoctorScheduleDto updateSchedule(
//             @PathVariable Long id,
//             @RequestBody DoctorScheduleDto dto){

//         return scheduleService.updateSchedule(id,dto);
//     }

//     @DeleteMapping("/{id}")
//     public String deleteSchedule(
//             @PathVariable Long id){

//         scheduleService.deleteSchedule(id);

//         return "Doctor schedule deleted successfully";
//     }

// }