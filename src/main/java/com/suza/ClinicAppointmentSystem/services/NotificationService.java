package com.suza.ClinicAppointmentSystem.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.suza.ClinicAppointmentSystem.dto.NotificationDto;
import com.suza.ClinicAppointmentSystem.model.Notification;
import com.suza.ClinicAppointmentSystem.model.User;
import com.suza.ClinicAppointmentSystem.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final ModelMapper modelMapper;

    // save user notification with the message sent
    public void sendNotification(User user, String message) {

        Notification notification = new Notification();

        notification.setUser(user);

        notification.setMessage(message);

        notificationRepository.save(notification);

    }

    // get user's notifications
    public List<NotificationDto> getUserNotifications(Long userId) {
        return notificationRepository
                .findByUserId(userId)
                .stream()
                .map(n->mapToDTO(n))
                .collect(Collectors.toList());

    }



    // Convert Notification Entity to Notification DTO
    private NotificationDto mapToDTO(Notification notification) {

        // Convert normal fields
        NotificationDto dto = modelMapper.map(notification,NotificationDto.class);

        // Add user id from relationship
        if (notification.getUser() != null) {
            dto.setUserId(notification.getUser().getId());

        }

        return dto;
    }

}
