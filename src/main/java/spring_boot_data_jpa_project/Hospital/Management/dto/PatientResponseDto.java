package spring_boot_data_jpa_project.Hospital.Management.dto;

import lombok.Data;
import spring_boot_data_jpa_project.Hospital.Management.entity.type.BloodGroupType;
import java.time.LocalDate;

@Data
public class PatientResponseDto {
    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private BloodGroupType bloodGroup;
}