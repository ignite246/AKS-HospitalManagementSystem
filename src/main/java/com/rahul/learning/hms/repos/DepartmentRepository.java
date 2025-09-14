package com.rahul.learning.hms.repos;

import com.rahul.learning.hms.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}