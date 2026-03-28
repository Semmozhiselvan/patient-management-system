/**
 * =============================================
 * PATIENT LIST COMPONENT
 * =============================================
 *
 * Displays all patients in a beautiful table.
 *
 * React Hooks used:
 *   useState  → To store patients data in component state
 *               (Component-oda data store pannurom)
 *   useEffect → Runs once when component loads (like componentDidMount)
 *               (Component load aagumbodhu oru thadavai run aagum)
 *
 * useNavigate → Programmatic navigation (code-la page change pannalam)
 *
 * 💡 Interview Tip: useEffect with empty dependency array [] runs only once.
 *    If you put a variable inside [], it runs every time that variable changes.
 */
import { useState, useEffect, useCallback } from "react";
import { useNavigate } from "react-router-dom";
import PatientService from "../services/PatientService";

function PatientList() {
  // ---- STATE ----
  const [patients, setPatients] = useState([]);       // All patients
  const [loading, setLoading] = useState(true);        // Loading indicator
  const [error, setError] = useState(null);            // Error message
  const [searchTerm, setSearchTerm] = useState("");    // Search filter
  
  // -- PAGINATION STATE --
  const [page, setPage] = useState(0);
  const [size, setSize] = useState(10);
  const [totalPages, setTotalPages] = useState(0);
  const [totalElements, setTotalElements] = useState(0);

  const navigate = useNavigate();

  // ---- FETCH PATIENTS ON LOAD OR WHEN PAGE/SEARCH CHANGES ----
  const fetchPatients = useCallback(() => {
    setLoading(true);
    PatientService.getAllPatients(page, size, searchTerm)
      .then((response) => {
        // Handle standard ApiResponse format here:
        const responseData = response.data; // This is the Page<PatientDTO> object
        if (response.success) {
           setPatients(responseData.content);
           setTotalPages(responseData.totalPages);
           setTotalElements(responseData.totalElements);
        } else {
           setError(response.message || "Failed to fetch patients.");
        }
      })
      .catch((err) => {
        setError("Failed to fetch patients. Is the backend running?");
        console.error("Error:", err);
      })
      .finally(() => {
        setLoading(false); // Fixes infinite/stuck loaders safely
      });
  }, [page, size, searchTerm]); 

  // Fix: useCallback ensures function reference doesn't change randomly
  // Empty dependency in useEffect was causing issues if it wasn't hooked up correctly 
  // with search and pagination, or it was incorrectly updating state triggering re-renders
  useEffect(() => {
    const delayDebounceFn = setTimeout(() => {
      fetchPatients();
    }, 500); // 500ms debounce for search terms

    return () => clearTimeout(delayDebounceFn);
  }, [fetchPatients]);

  // ---- DELETE PATIENT ----
  const handleDelete = (id, name) => {
    if (window.confirm(`Are you sure you want to delete ${name}?`)) {
      PatientService.deletePatient(id)
        .then(() => {
          // Re-fetch patients after delete
          fetchPatients();
        })
        .catch((err) => {
          setError("Failed to delete patient.");
          console.error("Error:", err);
        });
    }
  };

  // ---- MAP & FILTER PATIENTS ----
  // (Search validation done via Backend API now)
  const filteredPatients = patients;

  // ---- LOADING STATE ----
  if (loading) {
    return (
      <div className="loading-container">
        <div className="spinner"></div>
        <p>Loading patients...</p>
      </div>
    );
  }

  return (
    <div className="container">
      <div className="page-header">
        <div>
          <h1>📋 Patient Records</h1>
          <p className="subtitle">Manage all patient information</p>
        </div>
        <button className="btn btn-primary" onClick={() => navigate("/add")}>
          ➕ Add New Patient
        </button>
      </div>

      {error && <div className="alert alert-error">{error}</div>}

      {/* Search Bar */}
      <div className="search-bar">
        <input
          type="text"
          placeholder="🔍 Search by name, phone, or email..."
          value={searchTerm}
          onChange={(e) => {
            setSearchTerm(e.target.value);
            setPage(0); // Reset to first page on new search
          }}
          className="search-input"
        />
        <span className="patient-count">
          Total: {totalElements} patient{totalElements !== 1 ? "s" : ""}
        </span>
      </div>

      {/* Patient Table */}
      {filteredPatients.length === 0 ? (
        <div className="empty-state">
          <span className="empty-icon">🏥</span>
          <h3>No patients found</h3>
          <p>
            {searchTerm
              ? "Try a different search term"
              : "Click 'Add New Patient' to get started"}
          </p>
        </div>
      ) : (
        <div className="table-wrapper">
          <table className="table">
            <thead>
              <tr>
                <th>#</th>
                <th>Name</th>
                <th>Age</th>
                <th>Gender</th>
                <th>Phone</th>
                <th>Email</th>
                <th>Address</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {filteredPatients.map((patient, index) => (
                <tr key={patient.id}>
                  <td className="td-id">{page * size + index + 1}</td>
                  <td className="td-name">
                    <strong>{patient.firstName} {patient.lastName}</strong>
                  </td>
                  <td>{patient.age}</td>
                  <td>
                    <span className={`badge badge-${patient.gender.toLowerCase()}`}>
                      {patient.gender}
                    </span>
                  </td>
                  <td className="td-phone">{patient.phone}</td>
                  <td className="td-email">{patient.email || "—"}</td>
                  <td className="td-address">{patient.address || "—"}</td>
                  <td className="td-actions">
                    <button
                      className="btn btn-edit"
                      onClick={() => navigate(`/edit/${patient.id}`)}
                      title="Edit"
                    >
                      ✏️
                    </button>
                    <button
                      className="btn btn-delete"
                      onClick={() =>
                        handleDelete(
                          patient.id,
                          `${patient.firstName} ${patient.lastName}`
                        )
                      }
                      title="Delete"
                    >
                      🗑️
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
          
          {/* Pagination Controls */}
          {totalPages > 1 && (
            <div className="pagination">
              <button 
                onClick={() => setPage(page - 1)} 
                disabled={page === 0}
                className="btn btn-secondary btn-sm"
              >
                ⬅️ Prev
              </button>
              <span className="page-info">
                Page {page + 1} of {totalPages}
              </span>
              <button 
                onClick={() => setPage(page + 1)} 
                disabled={page >= totalPages - 1}
                className="btn btn-secondary btn-sm"
              >
                Next ➡️
              </button>
            </div>
          )}
        </div>
      )}
    </div>
  );
}

export default PatientList;
