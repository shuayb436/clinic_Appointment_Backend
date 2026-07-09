package com.suza.ClinicAppointmentSystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.suza.ClinicAppointmentSystem.dto.NotificationDto;
import com.suza.ClinicAppointmentSystem.services.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/notification")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // Patient/Doctor/Admin view notifications
    @GetMapping("/user/{userId}")
    public List<NotificationDto> getUserNotifications(
            @PathVariable Long userId) {

        return notificationService
                .getUserNotifications(userId);

    }

    // mark notification read
    @PutMapping("/{id}/read")
    public NotificationDto markAsRead(
            @PathVariable Long id) {

        return notificationService
                .markAsRead(id);

    }

}