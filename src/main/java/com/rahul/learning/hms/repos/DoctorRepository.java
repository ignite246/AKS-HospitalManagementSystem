package com.rahul.learning.hms.repos;

import com.rahul.learning.hms.entities.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
