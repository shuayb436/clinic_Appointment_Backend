// package com.suza.ClinicAppointmentSystem.services;

// import java.util.List;
// import java.util.stream.Collectors;

// import org.modelmapper.ModelMapper;
// import org.springframework.stereotype.Service;

// import com.suza.ClinicAppointmentSystem.dto.DoctorScheduleDto;
// import com.suza.ClinicAppointmentSystem.model.Doctor;
// import com.suza.ClinicAppointmentSystem.model.DoctorSchedule;
// import com.suza.ClinicAppointmentSystem.repository.DoctorRepository;
// import com.suza.ClinicAppointmentSystem.repository.DoctorScheduleRepository;

// import lombok.RequiredArgsConstructor;

// @Service
// @RequiredArgsConstructor
// public class DoctorScheduleService {

//     private final DoctorScheduleRepository scheduleRepository;
//     private final DoctorRepository doctorRepository;
//     private final ModelMapper modelMapper;

//     public DoctorScheduleDto createSchedule(DoctorScheduleDto dto){

//         Doctor doctor = doctorRepository.findById(dto.getDoctorId())
//                 .orElseThrow(() -> new RuntimeException("Doctor not found"));

//         DoctorSchedule schedule = modelMapper.map(dto, DoctorSchedule.class);

//         schedule.setDoctor(doctor);

//         DoctorSchedule saved = scheduleRepository.save(schedule);

//         return mapToDto(saved);
//     }

//     public List<DoctorScheduleDto> getAllSchedules(){

//         return scheduleRepository.findAll()
//                 .stream()
//                 .map(sche -> mapToDto(sche))
//                 .collect(Collectors.toList());
//     }

//     public List<DoctorScheduleDto> getSchedulesByDoctor(Long doctorId){

//         return scheduleRepository.findByDoctorId(doctorId)
//                 .stream()
//                 .map(sche -> mapToDto(sche))
//                 .collect(Collectors.toList());
//     }

//     public DoctorScheduleDto getScheduleById(Long id){

//         DoctorSchedule schedule = scheduleRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Schedule not found"));

//         return mapToDto(schedule);
//     }

//     public DoctorScheduleDto updateSchedule(Long id, DoctorScheduleDto dto){

//         DoctorSchedule schedule = scheduleRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Schedule not found"));

//         modelMapper.map(dto, schedule);

//         if(dto.getDoctorId()!=null){

//             Doctor doctor = doctorRepository.findById(dto.getDoctorId())
//                     .orElseThrow(() -> new RuntimeException("Doctor not found"));

//             schedule.setDoctor(doctor);
//         }

//         DoctorSchedule updated = scheduleRepository.save(schedule);

//         return mapToDto(updated);
//     }

//     public void deleteSchedule(Long id){

//         DoctorSchedule schedule = scheduleRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Schedule not found"));

//         scheduleRepository.delete(schedule);
//     }

//     private DoctorScheduleDto mapToDto(DoctorSchedule schedule){

//         DoctorScheduleDto dto = modelMapper.map(schedule, DoctorScheduleDto.class);

//         dto.setDoctorId(schedule.getDoctor().getId());

//         return dto;
//     }

// }


// // Doctor 1 (John Mwinyi - Cardiologist)
// // Monday
// // {
// //   "dayOfWeek": "MONDAY",
// //   "startTime": "08:00",
// //   "endTime": "16:00",
// //   "doctorId": 1
// // }
// // Wednesday
// // {
// //   "dayOfWeek": "WEDNESDAY",
// //   "startTime": "08:00",
// //   "endTime": "16:00",
// //   "doctorId": 1
// // }
// // Friday
// // {
// //   "dayOfWeek": "FRIDAY",
// //   "startTime": "09:00",
// //   "endTime": "15:00",
// //   "doctorId": 1
// // }
// // Doctor 2 (Amina Hassan - Pediatrician)
// // {
// //   "dayOfWeek": "TUESDAY",
// //   "startTime": "08:30",
// //   "endTime": "16:30",
// //   "doctorId": 2
// // }
// // {
// //   "dayOfWeek": "THURSDAY",
// //   "startTime": "08:30",
// //   "endTime": "16:30",
// //   "doctorId": 2
// // }
// //   {
// //   "dayOfWeek": "SATURDAY",
// //   "startTime": "09:00",
// //   "endTime": "13:00",
// //   "doctorId": 2
// // }