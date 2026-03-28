package com.patient.management.controller;

import com.patient.management.dto.ApiResponse;
import com.patient.management.dto.PatientDTO;
import com.patient.management.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * =============================================
 * PATIENT CONTROLLER (API / Presentation Layer)
 * =============================================
 *
 * @RestController → Combines @Controller + @ResponseBody
 *                   (Handles HTTP requests and returns JSON data)
 *                   Tanglish: Indha class HTTP request-a handle pannum,
 *                   JSON format-la response anuppum.
 *
 * @RequestMapping → Base URL for all endpoints in this controller
 *                   All URLs start with /api/patients
 *
 * @CrossOrigin   → Allows requests from React frontend (different port)
 *                   Tanglish: React port 5173-la run aagum, Spring Boot 8080-la
 *                   run aagum. Cross-origin allow pannalena, browser block pannidum.
 *
 * HTTP Methods:
 *   @PostMapping   → CREATE  (POST /api/patients)
 *   @GetMapping    → READ    (GET /api/patients)
 *   @PutMapping    → UPDATE  (PUT /api/patients/1)
 *   @DeleteMapping → DELETE  (DELETE /api/patients/1)
 *
 * @PathVariable → Extracts value from URL (e.g., /patients/{id} → id = 1)
 * @RequestBody  → Converts JSON from request body to Java object
 * @Valid        → Triggers validation annotations in Entity class
 *
 * 💡 Interview Tip: Controller is the entry point for all API requests.
 *    It should NOT contain business logic — delegate to Service layer.
 */
@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = {"http://localhost:5173", "http://127.0.0.1:5173"})  // Allow React frontend
public class PatientController {

    @Autowired
    private PatientService patientService;

    // =============================================
    // 1. CREATE - Add a new patient
    // POST http://localhost:8080/api/patients
    // =============================================
    @PostMapping
    public ResponseEntity<ApiResponse<PatientDTO>> createPatient(@Valid @RequestBody PatientDTO patientDTO) {
        PatientDTO savedPatient = patientService.createPatient(patientDTO);
        return new ResponseEntity<>(ApiResponse.success(savedPatient, "Patient created successfully"), HttpStatus.CREATED); // 201
    }

    // =============================================
    // 2. READ - Get all patients with Pagination
    // GET http://localhost:8080/api/patients?page=0&size=10&search=john
    // =============================================
    @GetMapping
    public ResponseEntity<ApiResponse<Page<PatientDTO>>> getAllPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search) {
            
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? 
                    Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
                    
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<PatientDTO> patients = patientService.getAllPatients(search, pageable);
        
        return ResponseEntity.ok(ApiResponse.success(patients, "Patients fetched successfully")); // 200
    }

    // =============================================
    // 3. READ - Get patient by ID
    // GET http://localhost:8080/api/patients/1
    // =============================================
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientDTO>> getPatientById(@PathVariable Long id) {
        PatientDTO patient = patientService.getPatientById(id);
        return ResponseEntity.ok(ApiResponse.success(patient, "Patient fetched successfully")); // 200
    }

    // =============================================
    // 4. UPDATE - Update patient details
    // PUT http://localhost:8080/api/patients/1
    // =============================================
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientDTO>> updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody PatientDTO patientDetails) {
        PatientDTO updatedPatient = patientService.updatePatient(id, patientDetails);
        return ResponseEntity.ok(ApiResponse.success(updatedPatient, "Patient updated successfully")); // 200
    }

    // =============================================
    // 5. DELETE - Delete a patient
    // DELETE http://localhost:8080/api/patients/1
    // =============================================
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Patient deleted successfully!")); // 200
    }
}
