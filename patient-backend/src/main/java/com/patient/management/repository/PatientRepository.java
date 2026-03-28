package com.patient.management.repository;

import com.patient.management.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * =============================================
 * PATIENT REPOSITORY (Data Access Layer)
 * =============================================
 *
 * @Repository → Marks this as a data access component
 *               (Indha interface database-oda interact pannum)
 *
 * JpaRepository<Patient, Long>:
 *   - Patient = Entity type (endha table use pannum)
 *   - Long    = Primary Key type (ID field-oda type)
 *
 * JpaRepository gives us FREE methods:
 *   - findAll()       → Get all patients
 *   - findById(id)    → Get one patient by ID
 *   - save(patient)   → Insert or Update a patient
 *   - deleteById(id)  → Delete a patient
 *   - count()         → Total number of patients
 *
 * Tanglish: Naama oru method-um ezhudha vendaam!
 *   JpaRepository extends panna, ellaa CRUD methods free-vaa kidaikkum.
 *
 * 💡 Interview Tip: Repository pattern separates data access logic
 *    from business logic. Spring Data JPA auto-implements methods at runtime.
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    
    // Pagination & Search Support!
    // Tanglish: Idhu oru search query create pannum. 
    // firstName, lastName, phone, email.. edhula match aanaalum results varum, page by page aaga varum!
    Page<Patient> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrPhoneContainingOrEmailContainingIgnoreCase(
            String firstName, 
            String lastName, 
            String phone, 
            String email, 
            Pageable pageable
    );
}
