/**
 * =============================================
 * PATIENT SERVICE - API Calls (Axios)
 * =============================================
 *
 * Axios = HTTP client library for making API requests
 * (Axios use panni backend API-kku request anuppuvom)
 *
 * baseURL = Backend server address
 *
 * 💡 Interview Tip: Always separate API calls into a service file.
 *    Components should focus on UI, not HTTP logic.
 */
import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api/patients";

// Create an Axios instance for centralized configuration
const axiosInstance = axios.create({
  baseURL: API_BASE_URL,
});

// Centralized error handling
axiosInstance.interceptors.response.use(
  (response) => {
    // Return standard ApiResponse.data directly if using wrapper
    return response.data;
  },
  (error) => {
    console.error("API Error:", error);
    return Promise.reject(error);
  }
);

class PatientService {
  // GET /api/patients → Get all patients with pagination & search
  getAllPatients(page = 0, size = 10, search = "") {
    let url = "/"; // Ensure it starts with a clean slash relative to baseURL if needed, but baseURL ends with 'patients'.
    // Actually, if baseURL is '.../api/patients', calling .get('') is '.../api/patients'.
    // If we want '.../api/patients?page=0', we should use .get('', {params: {page, size, search}})
    return axiosInstance.get("", {
      params: {
        page,
        size,
        search: search || undefined
      }
    });
  }

  // GET /api/patients/{id} → Get one patient
  getPatientById(id) {
    return axiosInstance.get(`/${id}`);
  }

  // POST /api/patients → Create a new patient
  createPatient(patient) {
    return axiosInstance.post("", patient);
  }

  // PUT /api/patients/{id} → Update a patient
  updatePatient(id, patient) {
    return axiosInstance.put(`/${id}`, patient);
  }

  // DELETE /api/patients/{id} → Delete a patient
  deletePatient(id) {
    return axiosInstance.delete(`/${id}`);
  }
}

// Export a single instance (Singleton pattern)
const patientServiceInstance = new PatientService();
export default patientServiceInstance;
