package com.healthcare.service;

import com.healthcare.entity.Prescription;

import java.util.List;

public interface PrescriptionService {
     Prescription create(Long patientId, Prescription prescription);

     List<Prescription> getByPatient(Long patientId);

    List<Prescription> getAll();


}
