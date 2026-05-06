package com.healthcare.service.impl;

import com.healthcare.entity.Patient;
import com.healthcare.exception.PatientNotFoundException;
import com.healthcare.repository.PatientRepository;
import com.healthcare.service.PatientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private static final Logger log = LoggerFactory.getLogger(PatientServiceImpl.class);

    private final PatientRepository repository;

    public PatientServiceImpl(PatientRepository repository) {
        this.repository = repository;
    }

    @Override
    public Patient create(Patient patient) {
        log.info("🟢 [PATIENT CREATE] Request received");
        log.info("📥 Data → name: {}, age: {}, gender: {}",
                patient.getName(), patient.getAge(), patient.getGender());

        Patient saved = repository.save(patient);

        log.info("✅ [PATIENT CREATED] ID: {}", saved.getId());
        return saved;
    }

    @Override
    public Patient getById(Long id) {
        log.info("🔍 [GET PATIENT BY ID] id: {}", id);

        Patient patient = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("❌ Patient not found with id: {}", id);
                    return new PatientNotFoundException("Patient not found with id: " + id);
                });

        log.info("✅ Patient found: {}", patient.getName());
        return patient;
    }

    @Override
    public Patient getByName(String name) {
        log.info("🔍 [GET PATIENT BY NAME] name: {}", name);

        Patient patient = repository.findByNameIgnoreCase(name);

        if (patient == null) {
            log.warn("⚠️ No patient found with name: {}", name);
        } else {
            log.info("✅ Patient found: id={}, name={}", patient.getId(), patient.getName());
        }

        return patient;
    }

    @Override
    public List<Patient> getAll() {
        log.info("📋 [GET ALL PATIENTS]");

        List<Patient> list = repository.findAll();

        log.info("📊 Total patients fetched: {}", list.size());
        return list;
    }

    @Override
    public Patient update(Long id, Patient patient) {
        log.info("✏️ [UPDATE PATIENT] id: {}", id);

        Patient existing = getById(id);

        log.info("📥 Updating → name: {}, age: {}, gender: {}",
                patient.getName(), patient.getAge(), patient.getGender());

        existing.setName(patient.getName());
        existing.setAge(patient.getAge());
        existing.setGender(patient.getGender());
        existing.setPhone(patient.getPhone());

        Patient updated = repository.save(existing);

        log.info("✅ Patient updated successfully: id={}", updated.getId());
        return updated;
    }

    @Override
    public void delete(Long id) {
        log.info("🗑️ [DELETE PATIENT] id: {}", id);

        repository.deleteById(id);

        log.info("✅ Patient deleted successfully: id={}", id);
    }
}