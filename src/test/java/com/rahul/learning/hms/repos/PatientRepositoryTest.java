package com.rahul.learning.hms.repos;

import com.rahul.learning.hms.entities.Patient;
import com.rahul.learning.hms.enums.BloodGroup;
import com.rahul.learning.hms.enums.Gender;
import org.assertj.core.api.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@Transactional
public class PatientRepositoryTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testFindAll() {
        final List<Patient> all = patientRepository.findAll();
        all.forEach(System.out::println);
    }

    @Test
    @Rollback
    public void testSaveAPatient() {
        Patient p1 = new Patient();
        p1.setName("Test");
        p1.setEmail("test@test.com");
        p1.setBloodGroup(BloodGroup.A_POSITIVE);
        p1.setGender(Gender.TRANSGENDER);
        p1.setBirthDate(LocalDate.of(1990, 12, 12));
        final Patient save = patientRepository.save(p1);

        Assertions.assertEquals(p1.getName(), save.getName());
    }


    @Test
    public void testFindByName() {
        String name = "Rahul";
        final List<Patient> patientsWithRahulName = patientRepository.findByName(name);
        final boolean b = patientsWithRahulName.stream().anyMatch(p -> !p.getName().equalsIgnoreCase(name));
        if (b) {
            Assertions.fail("Failed because list item have different patient other than Rahul");
        }
    }

    @Test
    public void testFindByBirthDateBetween(){
        final LocalDate start = LocalDate.of(1990, 1, 1);
        final LocalDate end = LocalDate.of(1995, 12, 31);
        final List<Patient> byBirthDateBetween = patientRepository.findByBirthDateBetween(start, end);
        System.out.println(byBirthDateBetween);
    }

    @Test
    public void testFindByBloodGroup(){
        final List<Patient> byBloodGroup = patientRepository.findByBloodGroup(BloodGroup.O_POSITIVE);
        System.out.println(byBloodGroup);
    }

    @Test
    public void testFindByBloodGroup2(){
        final List<Patient> byBloodGroup = patientRepository.findByBloodGroup2(BloodGroup.O_POSITIVE);
        System.out.println(byBloodGroup);
    }
}
