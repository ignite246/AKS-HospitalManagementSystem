package com.rahul.learning.hms.repos;

import com.rahul.learning.hms.entities.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}
