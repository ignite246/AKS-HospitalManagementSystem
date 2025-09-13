package com.rahul.learning.hms.repos;

import com.rahul.learning.hms.entities.Patient;
import com.rahul.learning.hms.enums.BloodGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByName(String name);
    List<Patient> findByNameOrEmail(String name, String email);
    List<Patient> findByBirthDateBetween(LocalDate start, LocalDate end);

    List<Patient> findByBloodGroup(BloodGroup bloodGroup);

    @Query("SELECT p FROM Patient p where p.bloodGroup = ?1")
    List<Patient> findByBloodGroup_JPQL(@Param("bloodGroup") BloodGroup bg);

    @Modifying
    @Query("UPDATE Patient p SET p.name = :newName WHERE p.id = :id")
    int updatePatientNameUsingId_JPQL(@Param("newName") String newName, @Param("id") Long patientId);

    @Query("SELECT p.gender, COUNT(p) AS patientCount FROM Patient p GROUP BY p.gender")
    List<Object[]> groupByGenderAndCountOfPatients();

    @Query("select p.bloodGroup, COUNT(p) AS patientCount FROM Patient p GROUP BY p.bloodGroup")
    List<Object[]> groupByBloodGroupAndCountOfPatients();

    @Query("SELECT p.gender AS patientGender, COUNT(p) AS patientCount FROM Patient p GROUP BY p.gender")
    List<Map<String,Object>> groupByGenderAndCountOfPatientsAsMap();

    @Query(value = "select * from patients", nativeQuery = true)
    List<Patient> findAllPatients_NativeQuery();

    @Query(value = "select * from patients", nativeQuery = true)
    Page<Patient> fetchLimitedPatients(Pageable pageable);

    @Query(value = "select * from patients", nativeQuery = true)
    Page<Patient> fetchLimitedPatientsSortedByName(PageRequest name);
}
