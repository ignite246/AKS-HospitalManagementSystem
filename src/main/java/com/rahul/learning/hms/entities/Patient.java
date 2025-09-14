package com.rahul.learning.hms.entities;

import com.rahul.learning.hms.enums.BloodGroup;
import com.rahul.learning.hms.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Patient to Insurance and Insurance to Patient has ONE-TO-ONE bidirectional mapping.
 * Why made bidirectional ?
 * Ans-> Normally Patient has Insurance information, but we want that Insurance should also have Patient Information,
 * so that Patient info can also be tracked from Insurance info,
 * But there is a problem; hibernate will create join column in both tables which is INCORRECT.
 * Hence, we need to specify that let Patient be the OWNING SIDE OF this bidirectional mapping,
 * so there will be only one JOIN Column which will be in Patient table
 *
 */

@Data
@Entity
@Table(
        name = "patients",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_patient_by_name_and_birthdate", columnNames = {"name", "birthDate"})
        },
        indexes = {
                @Index(name = "idx_patient_birth_date", columnList = "birthDate")
        }
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30, nullable = false)
    private String name;

    @ToString.Exclude
    private LocalDate birthDate;

    @Column(unique = true, length = 30)
    private String email;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToOne //default join column name will be generated as "insurance"_"id" [this field + pk of the insurance table]
    @JoinColumn(name = "patient_insurance_id") //to define join column properties/attributes //owning side
    private Insurance insurance;

    //one patient can have many appointments
    @OneToMany(mappedBy = "patient")
    private List<Appointment> appointments;

}
