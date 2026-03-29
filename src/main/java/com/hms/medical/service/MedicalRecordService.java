package com.hms.medical.service;

import com.hms.medical.dto.MedicalRecordDTO;
import com.hms.medical.model.MedicalRecord;
import com.hms.medical.repository.MedicalRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MedicalRecordService {

    @Autowired
    private MedicalRecordRepository repository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${patient.service.url}")
    private String patientServiceUrl;

    @Value("${doctor.service.url}")
    private String doctorServiceUrl;

    // ── CREATE ──────────────────────────────────────────────
    public MedicalRecordDTO createRecord(MedicalRecordDTO dto) {

        // Try to fetch patient name from Patient Service
        if (dto.getPatientName() == null || dto.getPatientName().isEmpty()) {
            try {
                @SuppressWarnings("unchecked")
                Map<String, Object> patient = restTemplate.getForObject(
                        patientServiceUrl + "/" + dto.getPatientId(), Map.class);
                if (patient != null) {
                    String firstName = (String) patient.getOrDefault("firstName", "");
                    String lastName  = (String) patient.getOrDefault("lastName", "");
                    dto.setPatientName((firstName + " " + lastName).trim());
                }
            } catch (Exception e) {
                // Patient service might be down — continue without name
                System.out.println("Warning: Could not fetch patient name. " + e.getMessage());
            }
        }

        // Try to fetch doctor name from Doctor Service
        if (dto.getDoctorName() == null || dto.getDoctorName().isEmpty()) {
            try {
                @SuppressWarnings("unchecked")
                Map<String, Object> doctor = restTemplate.getForObject(
                        doctorServiceUrl + "/" + dto.getDoctorId(), Map.class);
                if (doctor != null) {
                    String firstName = (String) doctor.getOrDefault("firstName", "");
                    String lastName  = (String) doctor.getOrDefault("lastName", "");
                    dto.setDoctorName(("Dr. " + firstName + " " + lastName).trim());
                }
            } catch (Exception e) {
                System.out.println("Warning: Could not fetch doctor name. " + e.getMessage());
            }
        }

        MedicalRecord record = mapToEntity(dto);
        MedicalRecord saved  = repository.save(record);
        return mapToDTO(saved);
    }

    // ── READ ALL ─────────────────────────────────────────────
    public List<MedicalRecordDTO> getAllRecords() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ── READ BY ID ───────────────────────────────────────────
    public Optional<MedicalRecordDTO> getRecordById(Long id) {
        return repository.findById(id).map(this::mapToDTO);
    }

    // ── READ BY PATIENT ──────────────────────────────────────
    public List<MedicalRecordDTO> getRecordsByPatientId(Long patientId) {
        return repository.findByPatientId(patientId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ── UPDATE ───────────────────────────────────────────────
    public Optional<MedicalRecordDTO> updateRecord(Long id, MedicalRecordDTO dto) {
        return repository.findById(id).map(existing -> {
            existing.setPatientId(dto.getPatientId());
            existing.setPatientName(dto.getPatientName());
            existing.setDoctorId(dto.getDoctorId());
            existing.setDoctorName(dto.getDoctorName());
            existing.setDiagnosis(dto.getDiagnosis());
            existing.setTreatment(dto.getTreatment());
            existing.setPrescription(dto.getPrescription());
            existing.setNotes(dto.getNotes());
            existing.setVisitDate(dto.getVisitDate());
            existing.setFollowUpDate(dto.getFollowUpDate());
            return mapToDTO(repository.save(existing));
        });
    }

    // ── DELETE ───────────────────────────────────────────────
    public boolean deleteRecord(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // ── MAPPERS ──────────────────────────────────────────────
    private MedicalRecord mapToEntity(MedicalRecordDTO dto) {
        MedicalRecord r = new MedicalRecord();
        r.setPatientId(dto.getPatientId());
        r.setPatientName(dto.getPatientName());
        r.setDoctorId(dto.getDoctorId());
        r.setDoctorName(dto.getDoctorName());
        r.setDiagnosis(dto.getDiagnosis());
        r.setTreatment(dto.getTreatment());
        r.setPrescription(dto.getPrescription());
        r.setNotes(dto.getNotes());
        r.setVisitDate(dto.getVisitDate());
        r.setFollowUpDate(dto.getFollowUpDate());
        return r;
    }

    private MedicalRecordDTO mapToDTO(MedicalRecord r) {
        MedicalRecordDTO dto = new MedicalRecordDTO();
        dto.setId(r.getId());
        dto.setPatientId(r.getPatientId());
        dto.setPatientName(r.getPatientName());
        dto.setDoctorId(r.getDoctorId());
        dto.setDoctorName(r.getDoctorName());
        dto.setDiagnosis(r.getDiagnosis());
        dto.setTreatment(r.getTreatment());
        dto.setPrescription(r.getPrescription());
        dto.setNotes(r.getNotes());
        dto.setVisitDate(r.getVisitDate());
        dto.setFollowUpDate(r.getFollowUpDate());
        dto.setCreatedAt(r.getCreatedAt());
        dto.setUpdatedAt(r.getUpdatedAt());
        return dto;
    }
}
