package com.suza.ClinicAppointmentSystem.model;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "notifications")
public class Notification extends BaseEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String message;


    // false = unread
    // true = already read
    private boolean readStatus;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}