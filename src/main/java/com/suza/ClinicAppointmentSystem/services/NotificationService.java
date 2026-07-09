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

    public void sendNotification(User user, String message) {

        Notification notification = new Notification();

        notification.setUser(user);

        notification.setMessage(message);

        notification.setReadStatus(false);

        notificationRepository.save(notification);

    }

    // get user's notifications
    public List<NotificationDto> getUserNotifications(
            Long userId) {

        return notificationRepository
                .findByUserId(userId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());

    }

    // mark notification as read
    public NotificationDto markAsRead(Long id) {

        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Notification not found"));

        notification.setReadStatus(true);

        return mapToDTO(
                notificationRepository.save(notification));

    }

    private NotificationDto mapToDTO(
            Notification notification) {

        return modelMapper.map(
                notification,
                NotificationDto.class);

    }

}
