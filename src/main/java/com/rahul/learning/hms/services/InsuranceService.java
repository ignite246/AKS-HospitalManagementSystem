package com.rahul.learning.hms.services;

import com.rahul.learning.hms.repos.AppointmentRepository;
import com.rahul.learning.hms.repos.InsuranceRepository;
import com.rahul.learning.hms.repos.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class InsuranceService {

    private InsuranceRepository insuranceRepository;
    private PatientRepository patientRepository;
}
