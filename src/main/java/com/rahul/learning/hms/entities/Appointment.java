package com.rahul.learning.hms.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(nullable = false, length = 500)
    private String reason;

    //many appointments to a patient
    @ManyToOne
    @JoinColumn(nullable = false, name = "patient_id")
    private Patient patient;

    //Many appointments can be handled by a doctor
    @ManyToOne
    @JoinColumn(nullable = false)
    private Doctor doctor;
}
