/**
 * =============================================
 * UPDATE PATIENT COMPONENT
 * =============================================
 *
 * Pre-filled form for editing existing patient details.
 *
 * useParams → Extracts :id from the URL (e.g., /edit/3 → id = 3)
 *             (URL-la irundhu ID-ya edukkum)
 *
 * useEffect → On load, fetches existing patient data by ID
 *             (Component load aagumbodhu, existing data-va fetch pannum)
 *
 * 💡 Interview Tip: This component reuses the same form structure as AddPatient.
 *    In production, you might create a shared PatientForm component (DRY principle).
 */
import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router-dom";
import PatientService from "../services/PatientService";

function UpdatePatient() {
  const { id } = useParams(); // Get patient ID from URL
  const navigate = useNavigate();

  // ---- FORM STATE ----
  const [patient, setPatient] = useState({
    firstName: "",
    lastName: "",
    age: "",
    gender: "",
    phone: "",
    email: "",
    address: "",
  });

  const [errors, setErrors] = useState({});
  const [submitting, setSubmitting] = useState(false);
  const [loading, setLoading] = useState(true);
  const [serverError, setServerError] = useState("");

  // ---- FETCH EXISTING PATIENT DATA ----
  useEffect(() => {
    PatientService.getPatientById(id)
      .then((response) => {
        if (response.success) {
           setPatient(response.data);
        } else {
           setServerError(response.message || "Patient not found.");
        }
      })
      .catch((err) => {
        setServerError("Patient not found.");
        console.error("Error:", err);
      })
      .finally(() => {
        setLoading(false);
      });
  }, [id]);

  // ---- HANDLE INPUT CHANGE ----
  const handleChange = (e) => {
    const { name, value } = e.target;
    setPatient({ ...patient, [name]: value });

    if (errors[name]) {
      setErrors({ ...errors, [name]: "" });
    }
  };

  // ---- CLIENT-SIDE VALIDATION ----
  const validate = () => {
    const newErrors = {};
                                             
    if (!patient.firstName.trim())
      newErrors.firstName = "First name is required";
    if (!patient.lastName.trim())
      newErrors.lastName = "Last name is required";
    if (!patient.age || patient.age < 0 || patient.age > 150)
      newErrors.age = "Enter valid age (0-150)";
    if (!patient.gender)
      newErrors.gender = "Select gender";
    if (!patient.phone.trim())
      newErrors.phone = "Phone is required";
    else if (!/^[0-9]{10}$/.test(patient.phone))
      newErrors.phone = "Phone must be 10 digits";
    if (patient.email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(patient.email))
      newErrors.email = "Enter a valid email";

    setErrors(newErrors);
    return Object.keys(newErrors).length === 0;
  };

  // ---- HANDLE FORM SUBMIT ----
  const handleSubmit = (e) => {
    e.preventDefault();
    setServerError("");

    if (!validate()) return;

    setSubmitting(true);

    const patientData = {
      ...patient,
      age: parseInt(patient.age),
    };

    PatientService.updatePatient(id, patientData)
      .then((response) => {
        if (response.success) {
           navigate("/"); // Go back to patient list
        } else {
           setSubmitting(false);
           setServerError(response.message || "Failed to update patient.");
        }
      })
      .catch((err) => {
        setSubmitting(false);
        if (err.response && err.response.data) {
          if (err.response.data.errors) {
            setErrors(err.response.data.errors);
          } else {
            setServerError(
              err.response.data.message || "Failed to update patient."
            );
          }
        } else {
          setServerError("Server is not reachable.");
        }
      });
  };

  if (loading) {
    return (
      <div className="loading-container">
        <div className="spinner"></div>
        <p>Loading patient data...</p>
      </div>
    );
  }

  return (
    <div className="container">
      <div className="form-card">
        <div className="form-header">
          <h2>✏️ Edit Patient</h2>
          <p>Update patient details below (ID: {id})</p>
        </div>

        {serverError && <div className="alert alert-error">{serverError}</div>}

        <form onSubmit={handleSubmit} className="form">
          {/* Row 1: First Name + Last Name */}
          <div className="form-row">
            <div className="form-group">
              <label htmlFor="firstName">First Name *</label>
              <input
                type="text"
                id="firstName"
                name="firstName"
                value={patient.firstName}
                onChange={handleChange}
                placeholder="Enter first name"
                className={errors.firstName ? "input-error" : ""}
              />
              {errors.firstName && (
                <span className="error-text">{errors.firstName}</span>
              )}
            </div>

            <div className="form-group">
              <label htmlFor="lastName">Last Name *</label>
              <input
                type="text"
                id="lastName"
                name="lastName"
                value={patient.lastName}
                onChange={handleChange}
                placeholder="Enter last name"
                className={errors.lastName ? "input-error" : ""}
              />
              {errors.lastName && (
                <span className="error-text">{errors.lastName}</span>
              )}
            </div>
          </div>

          {/* Row 2: Age + Gender */}
          <div className="form-row">
            <div className="form-group">
              <label htmlFor="age">Age *</label>
              <input
                type="number"
                id="age"
                name="age"
                value={patient.age}
                onChange={handleChange}
                placeholder="Enter age"
                min="0"
                max="150"
                className={errors.age ? "input-error" : ""}
              />
              {errors.age && (
                <span className="error-text">{errors.age}</span>
              )}
            </div>

            <div className="form-group">
              <label htmlFor="gender">Gender *</label>
              <select
                id="gender"
                name="gender"
                value={patient.gender}
                onChange={handleChange}
                className={errors.gender ? "input-error" : ""}
              >
                <option value="">Select Gender</option>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
              </select>
              {errors.gender && (
                <span className="error-text">{errors.gender}</span>
              )}
            </div>
          </div>

          {/* Row 3: Phone + Email */}
          <div className="form-row">
            <div className="form-group">
              <label htmlFor="phone">Phone Number *</label>
              <input
                type="text"
                id="phone"
                name="phone"
                value={patient.phone}
                onChange={handleChange}
                placeholder="10-digit phone number"
                maxLength="10"
                className={errors.phone ? "input-error" : ""}
              />
              {errors.phone && (
                <span className="error-text">{errors.phone}</span>
              )}
            </div>

            <div className="form-group">
              <label htmlFor="email">Email</label>
              <input
                type="email"
                id="email"
                name="email"
                value={patient.email}
                onChange={handleChange}
                placeholder="example@email.com"
                className={errors.email ? "input-error" : ""}
              />
              {errors.email && (
                <span className="error-text">{errors.email}</span>
              )}
            </div>
          </div>

          {/* Address */}
          <div className="form-group full-width">
            <label htmlFor="address">Address</label>
            <textarea
              id="address"
              name="address"
              value={patient.address || ""}
              onChange={handleChange}
              placeholder="Enter address"
              rows="3"
            />
          </div>

          {/* Buttons */}
          <div className="form-actions">
            <button
              type="button"
              className="btn btn-secondary"
              onClick={() => navigate("/")}
            >
              Cancel
            </button>
            <button
              type="submit"
              className="btn btn-primary"
              disabled={submitting}
            >
              {submitting ? "Updating..." : "💾 Update Patient"}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

export default UpdatePatient;
