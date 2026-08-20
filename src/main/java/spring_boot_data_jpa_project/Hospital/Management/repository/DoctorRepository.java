package spring_boot_data_jpa_project.Hospital.Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot_data_jpa_project.Hospital.Management.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}