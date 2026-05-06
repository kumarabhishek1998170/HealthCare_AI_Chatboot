package com.healthcare.controller;

import com.healthcare.dto.ApiResponse;
import com.healthcare.entity.Patient;
import com.healthcare.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public ApiResponse<Patient> create(@RequestBody Patient patient) {
        return ApiResponse.success(service.create(patient));
    }

    @GetMapping("/{id}")
    public ApiResponse<Patient> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @GetMapping
    public ApiResponse<List<Patient>> getAll() {
        return ApiResponse.success(service.getAll());
    }

    @PutMapping("/{id}")
    public ApiResponse<Patient> update(@PathVariable Long id, @RequestBody Patient patient) {
        return ApiResponse.success(service.update(id, patient));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ApiResponse.success(null);
    }
}