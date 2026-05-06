package com.healthcare.service;

import com.healthcare.entity.Patient;

import java.util.List;
import java.util.UUID;

public interface PatientService {

    Patient create(Patient patient);

    Patient getById(Long id);

    Patient getByName(String name);

    List<Patient> getAll();

    Patient update(Long id, Patient patient);

    void delete(Long id);
}