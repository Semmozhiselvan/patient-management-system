/**
 * =============================================
 * NAVBAR COMPONENT
 * =============================================
 *
 * Simple navigation bar using react-router-dom's Link.
 * Link component = <a> tag without page reload (SPA behavior)
 *
 * Tanglish: Normal <a> tag use pannaa page reload aagum.
 *   <Link> use pannaa, page reload illaamal content maathum.
 *   Idhudhaan Single Page Application (SPA) concept.
 */
import { Link, useLocation } from "react-router-dom";

function Navbar() {
  const location = useLocation();

  return (
    <nav className="navbar">
      <div className="navbar-container">
        <Link to="/" className="navbar-brand">
          <span className="brand-icon">🏥</span>
          <span className="brand-text">PatientCare</span>
        </Link>
        <div className="navbar-links">
          <Link
            to="/"
            className={`nav-link ${location.pathname === "/" ? "active" : ""}`}
          >
            📋 All Patients
          </Link>
          <Link
            to="/add"
            className={`nav-link ${location.pathname === "/add" ? "active" : ""}`}
          >
            ➕ Add Patient
          </Link>
        </div>
      </div>
    </nav>
  );
}

export default Navbar;
