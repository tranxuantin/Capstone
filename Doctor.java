package com.project.back_end.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorId;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String password;

    @ManyToOne
    @JoinColumn(name = "specialty_id")
    private Specialty specialty;

    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // ====================== Constructors ======================
    public Doctor() {
        this.createdAt = LocalDateTime.now();
    }

    public Doctor(String firstName, String lastName, String email, String phone, String password, Specialty specialty) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.specialty = specialty;
        this.createdAt = LocalDateTime.now();
    }

    // ====================== Getters and Setters ======================
    public Long getDoctorId() {
        return doctorId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Specialty getSpecialty() {
        return specialty;
    }

    public void setSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // ====================== Convenience Methods ======================
    /**
     * Trả về họ và tên đầy đủ của bác sĩ
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Kiểm tra xem bác sĩ có email hợp lệ
     */
    public boolean isEmailValid() {
        return email != null && email.contains("@");
    }
}
