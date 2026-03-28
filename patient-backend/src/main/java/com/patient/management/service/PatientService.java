package com.patient.management.service;

import com.patient.management.dto.PatientDTO;
import com.patient.management.entity.Patient;
import com.patient.management.exception.ResourceNotFoundException;
import com.patient.management.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * =============================================
 * PATIENT SERVICE (Business Logic Layer)
 * =============================================
 *
 * @Service → Marks this class as a service component
 *            (Business logic ellaam indha layer-la irukkum)
 *
 * @Autowired → Spring automatically injects the dependency
 *              (Spring thaanaa object create panni inject pannum)
 *              This is called "Dependency Injection" (DI)
 *
 * Tanglish: Controller directly database-kku poi data edukka koodaadhu.
 *   Service layer dhan middle-la irundhu business logic handle pannum.
 *   Like a manager between the boss (Controller) and the worker (Repository).
 *
 * 💡 Interview Tip: Service layer contains business logic.
 *    It acts as a bridge between Controller and Repository.
 *    This follows the "Separation of Concerns" principle.
 */
@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    // ✅ MAPPER METHOD: Entity to DTO
    private PatientDTO mapToDTO(Patient patient) {
        // return new PatientDTO(
        //         patient.getId(),
        //         patient.getFirstName(),
        //         patient.getLastName(),
        //         patient.getAge(),
        //         patient.getGender(),
        //         patient.getPhone(),
        //         patient.getEmail(),
        //         patient.getAddress()
        // );
        PatientDTO dto = new PatientDTO();

dto.setId(patient.getId());
dto.setFirstName(patient.getFirstName());
dto.setLastName(patient.getLastName());
dto.setAge(patient.getAge());
dto.setGender(patient.getGender());
dto.setPhone(patient.getPhone());
dto.setEmail(patient.getEmail());
dto.setAddress(patient.getAddress());

return dto;
    }

    // ✅ MAPPER METHOD: DTO to Entity
    private Patient mapToEntity(PatientDTO patientDTO) {
        Patient patient = new Patient();
        patient.setFirstName(patientDTO.getFirstName());
        patient.setLastName(patientDTO.getLastName());
        patient.setAge(patientDTO.getAge());
        patient.setGender(patientDTO.getGender());
        patient.setPhone(patientDTO.getPhone());
        patient.setEmail(patientDTO.getEmail());
        patient.setAddress(patientDTO.getAddress());
        return patient;
    }

    // ✅ CREATE - Add a new patient
    @Transactional
    public PatientDTO createPatient(PatientDTO patientDTO) {
        Patient patient = mapToEntity(patientDTO);
        Patient savedPatient = patientRepository.save(patient);
        return mapToDTO(savedPatient);
    }

    // ✅ READ - Get all patients with Pagination and Search
    @Transactional(readOnly = true)
    public Page<PatientDTO> getAllPatients(String search, Pageable pageable) {
        Page<Patient> patientsPage;
        
        if (search != null && !search.trim().isEmpty()) {
            patientsPage = patientRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrPhoneContainingOrEmailContainingIgnoreCase(
                    search, search, search, search, pageable
            );
        } else {
            patientsPage = patientRepository.findAll(pageable);
        }
        
        return patientsPage.map(this::mapToDTO);
    }

    // ✅ READ - Get patient by ID
    @Transactional(readOnly = true)
    public PatientDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        return mapToDTO(patient);
    }

    // ✅ UPDATE - Update patient details
    @Transactional
    public PatientDTO updatePatient(Long id, PatientDTO patientDetails) {
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));

        existingPatient.setFirstName(patientDetails.getFirstName());
        existingPatient.setLastName(patientDetails.getLastName());
        existingPatient.setAge(patientDetails.getAge());
        existingPatient.setGender(patientDetails.getGender());
        existingPatient.setPhone(patientDetails.getPhone());
        existingPatient.setEmail(patientDetails.getEmail());
        existingPatient.setAddress(patientDetails.getAddress());

        Patient updatedPatient = patientRepository.save(existingPatient);
        return mapToDTO(updatedPatient);
    }

    // ✅ DELETE - Remove a patient
    @Transactional
    public void deletePatient(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        patientRepository.delete(patient);
    }
}
