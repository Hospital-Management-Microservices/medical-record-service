# Medical Record Service
**HMS Microservices — Member 5 | Port 8085**

Part of the Hospital Management System built with Spring Boot + Neon.tech (PostgreSQL).

---

## Getting Started

### 1. Open in IntelliJ
File → Open → select the `medical-record-service` folder. IntelliJ will detect `pom.xml` and load Maven automatically.

### 2. Run the app
Run `MedicalRecordServiceApplication.java` — the `medical_records` table will be auto-created in Neon on first launch.

### 3. Access Swagger UI
```
http://localhost:8085/swagger-ui.html
```

### 4. Access via API Gateway
```
http://localhost:8080/medical-records
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/medical-records` | Create a new medical record |
| GET | `/medical-records` | Get all medical records |
| GET | `/medical-records/{id}` | Get a record by ID |
| GET | `/medical-records/patient/{patientId}` | Get all records for a patient |
| PUT | `/medical-records/{id}` | Update a record |
| DELETE | `/medical-records/{id}` | Delete a record |

---

## Inter-Service Communication

This service communicates with:
- **Patient Service** (port 8081) — to fetch patient name
- **Doctor Service** (port 8082) — to fetch doctor name

Both are accessed through the **API Gateway (port 8080)**. If other services are offline, this service still works — patient/doctor names will just be left blank.

---

## Database Schema

```
TABLE: medical_records
─────────────────────────────────────
id               BIGINT (PK, AUTO)
patient_id       BIGINT
patient_name     VARCHAR(100)
doctor_id        BIGINT
doctor_name      VARCHAR(100)
diagnosis        TEXT
treatment        TEXT
prescription     TEXT
notes            TEXT
visit_date       DATE
follow_up_date   DATE
created_at       TIMESTAMP
updated_at       TIMESTAMP
```

---


