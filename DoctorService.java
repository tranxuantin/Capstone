package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import com.project.back_end.models.Appointment;
import com.project.back_end.repo.DoctorRepository;
import com.project.back_end.repo.AppointmentRepository;
import com.project.back_end.repo.SpecialtyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final SpecialtyRepository specialtyRepository;
    private final AppointmentRepository appointmentRepository;

    @Autowired
    public DoctorService(DoctorRepository doctorRepository,
                         SpecialtyRepository specialtyRepository,
                         AppointmentRepository appointmentRepository) {
        this.doctorRepository = doctorRepository;
        this.specialtyRepository = specialtyRepository;
        this.appointmentRepository = appointmentRepository;
    }

    // ====================== CRUD Cơ bản ======================
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> findById(Long id) {
        return doctorRepository.findById(id);
    }

    @Transactional
    public Doctor create(Doctor doctor) {
        if (doctor.getSpecialty() != null) {
            Long specId = doctor.getSpecialty().getSpecialtyId();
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

    // ====================== Lấy thời gian khả dụng của bác sĩ ======================
    /**
     * Lấy danh sách các khung giờ còn trống của bác sĩ theo ngày cụ thể
     * Giả sử mỗi khung giờ là 30 phút, từ 8:00 đến 17:00
     */
    public List<LocalTime> getAvailableTimeSlots(Long doctorId, LocalDate date) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id " + doctorId));

        // Lấy tất cả cuộc hẹn đã được đặt của bác sĩ trong ngày đó
        List<Appointment> appointments = appointmentRepository.findByDoctorDoctorIdAndAppointmentDate(doctorId, date);

        // Danh sách tất cả khung giờ trong ngày (giả sử 30 phút mỗi slot từ 08:00 đến 17:00)
        List<LocalTime> allSlots = new ArrayList<>();
        LocalTime start = LocalTime.of(8, 0);
        LocalTime end = LocalTime.of(17, 0);

        while (!start.isAfter(end.minusMinutes(30))) {
            allSlots.add(start);
            start = start.plusMinutes(30);
        }

        // Lọc bỏ các khung giờ đã có cuộc hẹn
        Set<LocalTime> bookedSlots = appointments.stream()
                .map(Appointment::getAppointmentTime)
                .collect(Collectors.toSet());

        return allSlots.stream()
                .filter(slot -> !bookedSlots.contains(slot))
                .collect(Collectors.toList());
    }

    // ====================== Xác thực đăng nhập bác sĩ ======================
    /**
     * Kiểm tra email và mật khẩu của bác sĩ
     * Giả sử Doctor entity có trường password (được hash)
     */
    public boolean validateLogin(String email, String password) {
        Optional<Doctor> doctorOpt = Optional.ofNullable(doctorRepository.findByEmail(email));
        if (doctorOpt.isEmpty()) {
            return false;
        }

        Doctor doctor = doctorOpt.get();
        // Nếu lưu mật khẩu dạng hash, hãy sử
