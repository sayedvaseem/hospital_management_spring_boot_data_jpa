package spring_boot_data_jpa_project.Hospital.Management;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import spring_boot_data_jpa_project.Hospital.Management.entity.Patient;
import spring_boot_data_jpa_project.Hospital.Management.service.PatientService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static spring_boot_data_jpa_project.Hospital.Management.entity.type.BloodGroupType.A_POSITIVE;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientService patientService;

    @Test
    public void addPatient() {

        Patient patient = Patient.builder()
                .name("aaa")
                .birthDate(LocalDate.of(1999, 5, 10))
                .email("aa@gmail.com")
                .gender("Male")
                .bloodGroup(A_POSITIVE)
                .build();

        Patient savedPatient = patientService.createPatient(patient);

        assertNotNull(savedPatient);
        assertNotNull(savedPatient.getId());
    }

}