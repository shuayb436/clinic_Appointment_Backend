// package com.suza.ClinicAppointmentSystem.repository;

// import java.time.DayOfWeek;
// import java.util.List;

// import org.springframework.data.jpa.repository.JpaRepository;

// import com.suza.ClinicAppointmentSystem.model.DoctorSchedule;

// public interface DoctorScheduleRepository extends JpaRepository<DoctorSchedule, Long>{

//     List<DoctorSchedule> findByDoctorId(Long doctorId);

//     List<DoctorSchedule> findByDoctorIdAndDayOfWeek(Long doctorId, DayOfWeek dayOfWeek);

// }