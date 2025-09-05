package com.rahul.learning.hms.repos;

import com.rahul.learning.hms.entities.Patient;
import com.rahul.learning.hms.enums.BloodGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByName(String name);
    List<Patient> findByNameOrEmail(String name, String email);
    List<Patient> findByBirthDateBetween(LocalDate start, LocalDate end);

    List<Patient> findByBloodGroup(BloodGroup bloodGroup);

    @Query("SELECT p FROM Patient p where p.bloodGroup = ?1")
    List<Patient> findByBloodGroup2(@Param("bloodGroup") BloodGroup bg);
}
