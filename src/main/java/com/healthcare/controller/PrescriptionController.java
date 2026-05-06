package com.healthcare.controller;

import com.healthcare.dto.ApiResponse;
import com.healthcare.entity.Prescription;
import com.healthcare.service.PrescriptionService;
import com.healthcare.service.impl.PrescriptionServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    private final PrescriptionService service;

    public PrescriptionController(PrescriptionService service) {
        this.service = service;
    }

    @PostMapping("/{patientId}")
    public ApiResponse<Prescription> create(@PathVariable Long patientId,
                                            @RequestBody Prescription prescription) {
        return ApiResponse.success(service.create(patientId, prescription));
    }

    @GetMapping("/patient/{patientId}")
    public ApiResponse<List<Prescription>> getByPatient(@PathVariable Long patientId) {
        return ApiResponse.success(service.getByPatient(patientId));
    }
}
