package com.project.back_end.repo;

import com.project.back_end.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Tìm tất cả bệnh nhân theo họ (lastName)
    List<Patient> findByLastName(String lastName);

    // Tìm một bệnh nhân theo email
    Patient findByEmail(String email);

    // Kiểm tra sự tồn tại của email
    boolean existsByEmail(String email);
}
