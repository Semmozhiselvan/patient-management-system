/**
 * =============================================
 * APP.JSX - Main Application with Routing
 * =============================================
 *
 * BrowserRouter → Enables URL-based routing in our app
 * Routes        → Container for all Route definitions
 * Route         → Maps a URL path to a component
 *
 * Tanglish: URL maathumbodhu, endha component render aaganum-nu
 *   Route-la define pannuvom. Page reload illaamal maathidum!
 *
 * 💡 Interview Tip: React Router enables client-side routing (SPA).
 *    The page never reloads — only the component changes.
 */
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Navbar from "./components/Navbar";
import PatientList from "./components/PatientList";
import AddPatient from "./components/AddPatient";
import UpdatePatient from "./components/UpdatePatient";
import "./App.css";

function App() {
  return (
    <Router>
      <div className="app">
        <Navbar />
        <main className="main-content">
          <Routes>
            {/* Home page - Patient List */}
            <Route path="/" element={<PatientList />} />

            {/* Add new patient */}
            <Route path="/add" element={<AddPatient />} />

            {/* Edit existing patient (dynamic :id) */}
            <Route path="/edit/:id" element={<UpdatePatient />} />
          </Routes>
        </main>
        <footer className="footer">
          <p>🏥 PatientCare Management System &copy; 2026 | Built with React + Spring Boot</p>
        </footer>
      </div>
    </Router>
  );
}

export default App;
