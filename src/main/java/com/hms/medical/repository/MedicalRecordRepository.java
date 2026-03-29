package com.hms.medical.repository;

import com.hms.medical.model.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

    // Find all records for a specific patient
    List<MedicalRecord> findByPatientId(Long patientId);

    // Find all records for a specific doctor
    List<MedicalRecord> findByDoctorId(Long doctorId);
}
