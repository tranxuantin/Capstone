package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import com.project.back_end.repo.DoctorRepository;
import com.project.back_end.repo.SpecialtyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final SpecialtyRepository specialtyRepository;

    @Autowired
    public DoctorService(DoctorRepository doctorRepository,
                         SpecialtyRepository specialtyRepository) {
        this.doctorRepository = doctorRepository;
        this.specialtyRepository = specialtyRepository;
    }

    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> findById(Long id) {
        return doctorRepository.findById(id);
    }

    @Transactional
    public Doctor create(Doctor doctor) {
        // kiểm tra chuyên khoa nếu cần
        if (doctor.getSpecialty() != null) {
            Long specId = doctor.getSpecialty().getSpecialtyId();
            // giả sử Specialty có phương thức findById
            specialtyRepository.findById(specId)
                .orElseThrow(() -> new IllegalArgumentException("Specialty not found with id " + specId));
        }
        return doctorRepository.save(doctor);
    }

    @Transactional
    public Doctor update(Long id, Doctor details) {
        Doctor existing = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id " + id));
        existing.setFirstName(details.getFirstName());
        existing.setLastName(details.getLastName());
        existing.setEmail(details.getEmail());
        existing.setPhone(details.getPhone());
        if (details.getSpecialty() != null) {
            Long specId = details.getSpecialty().getSpecialtyId();
            specialtyRepository.findById(specId)
                .orElseThrow(() -> new IllegalArgumentException("Specialty not found with id " + specId));
            existing.setSpecialty(details.getSpecialty());
        }
        return doctorRepository.save(existing);
    }

    @Transactional
    public boolean delete(Long id) {
        if (!doctorRepository.existsById(id)) {
            return false;
        }
        doctorRepository.deleteById(id);
        return true;
    }
}
