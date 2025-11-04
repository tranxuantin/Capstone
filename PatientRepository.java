package com.project.back_end.repo;

import com.project.back_end.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Patient entity
 * Provides methods to perform CRUD operations and custom queries
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    /**
     * Find a patient by their email address
     * @param email the email of the patient
     * @return an Optional containing the patient if found
     */
    Optional<Patient> findByEmail(String email);

    /**
     * Find all patients with a given last name
     * @param lastName the last name of the patient
     * @return a list of patients matching the last name
     */
    List<Patient> findByLastName(String lastName);

    /**
     * Find all patients with a given first name
     * @param firstName the first name of the patient
     * @return a list of patients matching the first name
     */
    List<Patient> findByFirstName(String firstName);

    /**
     * Find all patients by phone number
     * @param phone the phone number of the patient
     * @return a list of patients with the matching phone number
     */
    List<Patient> findByPhone(String phone);
}
