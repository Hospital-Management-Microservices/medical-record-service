package com.hms.medical.controller;

import com.hms.medical.dto.MedicalRecordDTO;
import com.hms.medical.service.MedicalRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medical-records")
@Tag(name = "Medical Records", description = "Medical Record Management API")
@CrossOrigin(origins = "*")
public class MedicalRecordController {

    @Autowired
    private MedicalRecordService service;

    // POST /medical-records
    @PostMapping
    @Operation(summary = "Create a new medical record")
    public ResponseEntity<MedicalRecordDTO> createRecord(@RequestBody MedicalRecordDTO dto) {
        MedicalRecordDTO created = service.createRecord(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // GET /medical-records
    @GetMapping
    @Operation(summary = "Get all medical records")
    public ResponseEntity<List<MedicalRecordDTO>> getAllRecords() {
        return ResponseEntity.ok(service.getAllRecords());
    }

    // GET /medical-records/{id}
    @GetMapping("/{id}")
    @Operation(summary = "Get a medical record by ID")
    public ResponseEntity<MedicalRecordDTO> getRecordById(@PathVariable Long id) {
        return service.getRecordById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /medical-records/patient/{patientId}
    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get all medical records for a specific patient")
    public ResponseEntity<List<MedicalRecordDTO>> getRecordsByPatient(@PathVariable Long patientId) {
        List<MedicalRecordDTO> records = service.getRecordsByPatientId(patientId);
        if (records.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(records);
    }

    // PUT /medical-records/{id}
    @PutMapping("/{id}")
    @Operation(summary = "Update an existing medical record")
    public ResponseEntity<MedicalRecordDTO> updateRecord(
            @PathVariable Long id,
            @RequestBody MedicalRecordDTO dto) {
        return service.updateRecord(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /medical-records/{id}
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a medical record by ID")
    public ResponseEntity<String> deleteRecord(@PathVariable Long id) {
        if (service.deleteRecord(id)) {
            return ResponseEntity.ok("Medical record deleted successfully.");
        }
        return ResponseEntity.notFound().build();
    }
}
