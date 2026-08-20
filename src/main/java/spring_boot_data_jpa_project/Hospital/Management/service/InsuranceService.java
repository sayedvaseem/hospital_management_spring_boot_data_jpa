package spring_boot_data_jpa_project.Hospital.Management.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring_boot_data_jpa_project.Hospital.Management.entity.Insurance;
import spring_boot_data_jpa_project.Hospital.Management.entity.Patient;
import spring_boot_data_jpa_project.Hospital.Management.repository.InsuranceRepository;
import spring_boot_data_jpa_project.Hospital.Management.repository.PatientRepository;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance,Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("Patient not found by id: "+ patientId));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        return patient;
    }
}
