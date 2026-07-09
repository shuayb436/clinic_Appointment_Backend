package com.suza.ClinicAppointmentSystem.dto;


import java.time.LocalDateTime;

import lombok.Data;


@Data
public class NotificationDto {


    private Long id;


    private String message;


    private boolean readStatus;


    private LocalDateTime createdAt;


}