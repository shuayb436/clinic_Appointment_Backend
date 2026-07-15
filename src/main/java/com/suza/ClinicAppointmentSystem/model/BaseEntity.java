package com.suza.ClinicAppointmentSystem.model;

import java.time.LocalDateTime;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;


@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {


    private LocalDateTime createdAt = LocalDateTime.now();


    private LocalDateTime updatedAt = LocalDateTime.now();


}
// import java.time.LocalDateTime;

// import jakarta.persistence.MappedSuperclass;
// import jakarta.persistence.PrePersist;
// import jakarta.persistence.PreUpdate;
// import jakarta.persistence.Column;

// import lombok.Data;

// @Data
// @MappedSuperclass
// public abstract class BaseEntity {


//     @Column(updatable = false)
//     private LocalDateTime createdAt;


//     private LocalDateTime updatedAt;



//     @PrePersist
//     public void onCreate(){

//         createdAt = LocalDateTime.now();

//         updatedAt = LocalDateTime.now();

//     }


//     @PreUpdate
//     public void onUpdate(){

//         updatedAt = LocalDateTime.now();

//     }

// }