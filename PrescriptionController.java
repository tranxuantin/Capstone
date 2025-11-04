package com.project.back_end.controllers;

import com.project.back_end.models.Prescription;
import com.project.back_end.services.PrescriptionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @Autowired
    public PrescriptionController(PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    // ====================== Get all prescriptions ======================
    @GetMapping
    public ResponseEntity<List<Prescription>> getAllPrescriptions() {
        return ResponseEntity.ok(prescriptionService.findAll());
    }

    // ====================== Get prescription by ID ======================
    @GetMapping("/{id}")
    public ResponseEntity<Prescription> getPrescriptionById(@PathVariable Long id) {
        return prescriptionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ====================== Create new prescription ======================
    @PostMapping
    public ResponseEntity<?> createPrescription(@Valid @RequestBody Prescription prescription) {
        try {
            Prescription saved = prescriptionService.create(prescription);
            return ResponseEntity.ok(saved);
        } catch (Exception ex) {
            // Basic error handling
            return ResponseEntity.badRequest().body("Failed to create prescription: " + ex.getMessage());
        }
    }

    // ====================== Update prescription ======================
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePrescription(@PathVariable Long id, @Valid @RequestBody Prescription prescription) {
        try {
            Prescription updated = prescriptionService.update(id, prescription);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("Failed to update prescription: " + ex.getMessage());
        }
    }

    // ====================== Delete prescription ======================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePrescription(@PathVariable Long id) {
        boolean deleted = prescriptionService.delete(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
