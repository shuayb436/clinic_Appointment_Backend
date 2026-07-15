package com.suza.ClinicAppointmentSystem.dto;


import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;


@Data
public class NotificationDto {


    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;


    private String message;

    private LocalDateTime createdAt;

    private Long userId;


}