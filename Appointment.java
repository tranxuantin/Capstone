package com.project.back_end.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointmentId;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @NotNull(message = "Appointment time cannot be null")
    @Future(message = "Appointment time must be in the future")
    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(nullable = false)
    private String status; // e.g., Scheduled, Completed, Cancelled

    @Column(nullable = true)
    private String notes;

    // ====================== Constructors ======================
    public Appointment() {}

    public Appointment(Doctor doctor, Patient patient, LocalDateTime appointmentTime, String status, String notes) {
        this.doctor = doctor;
        this.patient = patient;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.notes = notes;
    }

    // ====================== Getters and Setters ======================
    public Long getAppointmentId() {
        return appointmentId;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalDateTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // ====================== Convenience Methods ======================
    /**
     * Kiểm tra xem cuộc hẹn có xảy ra trong tương lai
     */
    public boolean isFutureAppointment() {
        return appointmentTime != null && appointmentTime.isAfter(LocalDateTime.now());
    }

    /**
     * Hiển thị thông tin ngắn gọn của cuộc hẹn
     */
    public String getSummary() {
        return String.format("Appointment[%d] with Dr.%s and Patient %s at %s",
                appointmentId,
                doctor.getFullName(),
                patient.getFullName(),
                appointmentTime.toString());
    }
}
