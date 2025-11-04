package com.project.back_end.services;

import com.project.back_end.models.Appointment;
import com.project.back_end.models.Doctor;
import com.project.back_end.models.Patient;
import com.project.back_end.repositories.AppointmentRepository;
import com.project.back_end.repositories.DoctorRepository;
import com.project.back_end.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Autowired
    public AppointmentService(AppointmentRepository appointmentRepository,
                              DoctorRepository doctorRepository,
                              PatientRepository patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }

    public Optional<Appointment> findById(Long id) {
        return appointmentRepository.findById(id);
    }

    @Transactional
    public Appointment create(Long patientId, Long doctorId, LocalDate date, LocalTime time) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with id " + patientId));
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id " + doctorId));

        // Optionally: check if doctor already has appointment at that date/time
        boolean conflict = appointmentRepository.existsByDoctorAndAppointmentDateAndAppointmentTime(doctor, date, time);
        if (conflict) {
            throw new IllegalStateException("Doctor already has an appointment at this date/time");
        }

        Appointment appt = new Appointment();
        appt.setPatient(patient);
        appt.setDoctor(doctor);
        appt.setAppointmentDate(date);
        appt.setAppointmentTime(time);
        appt.setStatus("BOOKED");

        return appointmentRepository.save(appt);
    }

    @Transactional
    public Appointment updateStatus(Long appointmentId, String newStatus) {
        Appointment appt = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found with id " + appointmentId));
        appt.setStatus(newStatus);
        return appointmentRepository.save(appt);
    }

    @Transactional
    public boolean delete(Long appointmentId) {
        if (!appointmentRepository.existsById(appointmentId)) {
            return false;
        }
        appointmentRepository.deleteById(appointmentId);
        return true;
    }

    public List<Appointment> findByPatientId(Long patientId) {
        return appointmentRepository.findByPatientPatientId(patientId);
    }

    public List<Appointment> findByDoctorId(Long doctorId) {
        return appointmentRepository.findByDoctorDoctorId(doctorId);
    }
}
