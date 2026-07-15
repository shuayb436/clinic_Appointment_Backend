package com.suza.ClinicAppointmentSystem.dto;

import java.time.LocalDate;
import java.time.LocalTime;
// import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.suza.ClinicAppointmentSystem.enums.AppointmentStatus;
// import com.suza.ClinicAppointmentSystem.model.MedicalRecord;

import lombok.Data;


@Data
public class AppointmentDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;
    
    private LocalDate appointmentDate;
    
    private LocalTime appointmentTime;
    
//     This prevents users from sending:
// {
//     "appointmentStatus":"APPROVED"
// }
// during booking.
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private AppointmentStatus appointmentStatus;
    
    private String reason;
    
    // fwrd r/ship foreign key lazima zijazwe
    private Long patientId;
    
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String patientName;//tumeeka hii ili dovtor aone name pia sio id tu
    
    private Long doctorId;
    
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String doctorSpecialization;
    
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String doctorName;
    
    // @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    // private List<DoctorScheduleDto> doctorSchedules;
    
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long userId;//for notificstion kuview ya user fulani
    
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private MedicalRecordDto medicalRecord;

}
