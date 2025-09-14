package com.rahul.learning.hms.repos;

import com.rahul.learning.hms.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}