package com.healthcare.service.impl;

import com.healthcare.entity.Patient;
import com.healthcare.entity.Prescription;
import com.healthcare.exception.PatientNotFoundException;
import com.healthcare.repository.PatientRepository;
import com.healthcare.repository.PrescriptionRepository;
import com.healthcare.service.PrescriptionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    private static final Logger log = LoggerFactory.getLogger(PrescriptionServiceImpl.class);

    private final PrescriptionRepository prescriptionRepo;
    private final PatientRepository patientRepo;

    public PrescriptionServiceImpl(PrescriptionRepository prescriptionRepo,
                                   PatientRepository patientRepo) {
        this.prescriptionRepo = prescriptionRepo;
        this.patientRepo = patientRepo;
    }

    public Prescription create(Long patientId, Prescription prescription) {
        log.info("🟢 [CREATE PRESCRIPTION] Request for patientId: {}", patientId);

        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> {
                    log.error("❌ Patient not found for prescription creation: {}", patientId);
                    return new PatientNotFoundException("Patient not found");
                });

        log.info("📥 Prescription Data → notes: {}, medicines: {}",
                prescription.getDoctorNotes(), prescription.getMedicines());

        prescription.setPatient(patient);

        Prescription saved = prescriptionRepo.save(prescription);

        log.info("✅ Prescription created with id: {}", saved.getId());
        return saved;
    }

    public List<Prescription> getByPatient(Long patientId) {
        log.info("🔍 [GET PRESCRIPTIONS BY PATIENT] patientId: {}", patientId);

        if (!patientRepo.existsById(patientId)) {
            log.error("❌ Patient not found: {}", patientId);
            throw new PatientNotFoundException("Patient not found");
        }

        List<Prescription> list = prescriptionRepo.findByPatientId(patientId);

        log.info("📊 Total prescriptions found: {}", list.size());
        return list;
    }

    @Override
    public List<Prescription> getAll() {
        log.info("📋 [GET ALL PRESCRIPTIONS]");

        List<Prescription> list = prescriptionRepo.findAll();

        log.info("📊 Total prescriptions fetched: {}", list.size());
        return list;
    }
}