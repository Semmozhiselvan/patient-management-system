# 🏥 Patient Management System - Complete Guide

A full-stack CRUD app: **React (Vite)** + **Spring Boot** + **MySQL**

---

## 📁 Project Structure

```
Anti_project_/
├── patient-backend/           ← Spring Boot (Java)
│   ├── pom.xml
│   └── src/main/java/com/patient/management/
│       ├── PatientManagementApplication.java    ← Entry point
│       ├── entity/Patient.java                  ← DB Table model
│       ├── repository/PatientRepository.java    ← Data access
│       ├── service/PatientService.java          ← Business logic
│       ├── controller/PatientController.java    ← REST APIs
│       └── exception/
│           ├── ResourceNotFoundException.java   ← Custom 404
│           └── GlobalExceptionHandler.java      ← Error handler
│
├── patient-frontend/          ← React (Vite)
│   └── src/
│       ├── components/
│       │   ├── AddPatient.jsx      ← Add form
│       │   ├── PatientList.jsx     ← Table + search
│       │   ├── UpdatePatient.jsx   ← Edit form
│       │   └── Navbar.jsx          ← Navigation
│       ├── services/
│       │   └── PatientService.js   ← API calls (axios)
│       ├── App.jsx                 ← Router setup
│       ├── App.css                 ← Styling
│       └── main.jsx                ← React entry
│
└── GUIDE.md                   ← This file!
```

---

## 🚀 How to Run

### Step 1: Create MySQL Database

```sql
CREATE DATABASE patient_db;
```

> Tables are auto-created by Hibernate (`ddl-auto=update`).

### Step 2: Start Backend

```bash
cd patient-backend
mvn spring-boot:run
```

Backend runs at: `http://localhost:8080`

### Step 3: Start Frontend

```bash
cd patient-frontend
npm run dev
```

Frontend runs at: `http://localhost:5173`

---

## 🔗 Full Application Flow

```
User clicks "Add Patient"
  → React form collects data (useState)
  → axios.post("/api/patients", data) sends to backend
  → @RestController receives the request
  → @Service processes business logic
  → @Repository saves to MySQL via JPA
  → MySQL stores the row
  → Response flows back: DB → Repository → Service → Controller → axios → React UI updates
```

**Tanglish Explanation:**
> User form-la details enter pannu → React axios use panni backend-kku data anuppum →
> Controller data receive pannum → Service logic handle pannum → Repository database-la save pannum →
> MySQL-la data store aagum → Response thirumba varum → React-la UI update aagum!

---

## 📝 Spring Boot Annotations Explained

| Annotation | Meaning | Tanglish |
|---|---|---|
| `@SpringBootApplication` | Main class, auto-config + scan | Indha class dhan app-oda starting point |
| `@RestController` | Handles HTTP + returns JSON | HTTP request-a handle panni JSON return pannum |
| `@RequestMapping` | Base URL path | Ellaa endpoint-kkum base URL set pannum |
| `@GetMapping` | Handles GET requests | Data fetch panna use pannum |
| `@PostMapping` | Handles POST requests | Pudhu data create panna use pannum |
| `@PutMapping` | Handles PUT requests | Existing data update panna use pannum |
| `@DeleteMapping` | Handles DELETE requests | Data delete panna use pannum |
| `@Service` | Business logic class | Business logic vaikkum class |
| `@Repository` | Data access class | Database interact pannum class |
| `@Entity` | Maps class to DB table | Java class = DB table-nu sollidhu |
| `@Id` | Primary key field | Primary key endha field-nu mark pannum |
| `@GeneratedValue` | Auto-increment ID | ID auto-vaa increase aagum |
| `@Autowired` | Auto dependency injection | Spring thaanaa object inject pannum |
| `@Valid` | Triggers validation | Validation rules check pannum |
| `@ControllerAdvice` | Global exception handler | Ellaa error-aiyum oru idam-la handle pannum |
| `@CrossOrigin` | Allow other origins (CORS) | React frontend-kku access kudukum |
| `@PathVariable` | Extract from URL | URL-la irundhu value edukkum |
| `@RequestBody` | JSON to Java object | Request body JSON-a Java object-aa maathum |

---

## 🔬 REST API Endpoints

| Method | URL | Description | Request Body |
|--------|-----|-------------|--------------|
| POST | `/api/patients` | Add patient | JSON |
| GET | `/api/patients` | Get all patients | — |
| GET | `/api/patients/{id}` | Get by ID | — |
| PUT | `/api/patients/{id}` | Update patient | JSON |
| DELETE | `/api/patients/{id}` | Delete patient | — |

### Sample JSON Body:

```json
{
  "firstName": "Arun",
  "lastName": "Kumar",
  "age": 28,
  "gender": "Male",
  "phone": "9876543210",
  "email": "arun@gmail.com",
  "address": "Chennai, Tamil Nadu"
}
```

### Test with Postman:

1. Open Postman → select **POST** → URL: `http://localhost:8080/api/patients`
2. Go to **Body** tab → select **raw** → **JSON**
3. Paste the sample JSON above → Click **Send**
4. You should get `201 Created` with the saved patient (including auto-generated ID)
5. Try **GET** `http://localhost:8080/api/patients` to see all patients

---

## ⚛️ React Hooks Explained

| Hook | Purpose | Tanglish |
|------|---------|----------|
| `useState` | Store & update component data | Component-oda data store pannum, update pannalum re-render aagum |
| `useEffect` | Run code on component load/update | Component load aagumbodhu oru function run aagum |
| `useNavigate` | Programmatic page navigation | Code-la irundhu vera page-kku navigate pannum |
| `useParams` | Get URL parameters | URL-la irundhu :id maathiri values edukkum |

---

## 📊 MySQL Table Structure

```sql
-- Hibernate auto-creates this table from @Entity
CREATE TABLE patients (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(50) NOT NULL,
  last_name VARCHAR(50) NOT NULL,
  age INT NOT NULL,
  gender VARCHAR(10) NOT NULL,
  phone VARCHAR(10) NOT NULL UNIQUE,
  email VARCHAR(255) UNIQUE,
  address VARCHAR(200)
);

-- Sample Data
INSERT INTO patients VALUES 
(1, 'Arun', 'Kumar', 28, 'Male', '9876543210', 'arun@gmail.com', 'Chennai'),
(2, 'Priya', 'Sharma', 25, 'Female', '9123456789', 'priya@gmail.com', 'Mumbai'),
(3, 'Raj', 'Patel', 45, 'Male', '9988776655', 'raj@gmail.com', 'Delhi');
```

> **Note**: You don't need to run this SQL manually! Hibernate creates the table automatically when you start the backend. Just create the database (`patient_db`) and the rest is handled.

---

## 🎯 Interview Tips

### Architecture
- **3-Tier Architecture**: Controller → Service → Repository (Separation of Concerns)
- **Why layers?** Each layer has a single responsibility — easy to test, maintain, and scale
- **DTO Pattern**: In production, use DTOs (Data Transfer Objects) instead of exposing Entity directly

### Spring Boot
- `@SpringBootApplication` = `@Configuration` + `@EnableAutoConfiguration` + `@ComponentScan`
- Spring uses **IoC (Inversion of Control)** — Spring creates and manages objects, not you
- `@Autowired` = Dependency Injection — Spring auto-wires dependencies

### React
- **Controlled Components**: Input value controlled by React state (`useState`)
- **Virtual DOM**: React updates only changed parts, not entire page (fast!)
- **SPA**: Single Page Application — no page reloads, only component swaps

### REST API
- **Stateless**: Each request is independent, no session stored on server
- **HTTP Status Codes**: 200 OK, 201 Created, 400 Bad Request, 404 Not Found, 500 Server Error
- **CORS**: Cross-Origin Resource Sharing — needed when frontend & backend on different ports

### Clean Code Practices Used
1. ✅ Separate layers (Controller, Service, Repository)
2. ✅ Custom exceptions with meaningful messages
3. ✅ Global exception handler (`@ControllerAdvice`)
4. ✅ Validation on both client and server
5. ✅ Service file for API calls (not in components)
6. ✅ Consistent naming conventions
7. ✅ Responsive design

---

## ⚠️ Common Issues

| Problem | Solution |
|---------|----------|
| `Communications link failure` | Start MySQL service first |
| `Access denied for user 'root'` | Check username/password in `application.properties` |
| `CORS error in browser` | `@CrossOrigin` is set on Controller — verify port match |
| `Port 8080 already in use` | Kill existing process: `netstat -ano \| findstr :8080` then `taskkill /PID <pid> /F` |
| Frontend shows empty table | Make sure backend is running on port 8080 |
