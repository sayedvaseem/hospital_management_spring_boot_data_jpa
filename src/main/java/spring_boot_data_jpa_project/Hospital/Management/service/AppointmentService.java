package spring_boot_data_jpa_project.Hospital.Management.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring_boot_data_jpa_project.Hospital.Management.entity.Appointment;
import spring_boot_data_jpa_project.Hospital.Management.entity.Doctor;
import spring_boot_data_jpa_project.Hospital.Management.entity.Patient;
import spring_boot_data_jpa_project.Hospital.Management.repository.AppointmentRepository;
import spring_boot_data_jpa_project.Hospital.Management.repository.DoctorRepository;
import spring_boot_data_jpa_project.Hospital.Management.repository.PatientRepository;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createAppointment(Appointment appointment,Long patientId,Long doctorId){

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new EntityNotFoundException("patient not found by ID : "+ patientId));
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(()-> new EntityNotFoundException("Doctor not found by ID : "+ doctorId));

        if(appointment.getId() != null) throw new IllegalArgumentException("Appointment should not have ID");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);

        return appointmentRepository.save(appointment);
    }
}
