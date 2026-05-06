package com.healthcare.exception;

public enum ErrorCode {

    PATIENT_NOT_FOUND("HC_001", "Patient not found"),
    VALIDATION_ERROR("HC_002", "Validation failed"),
    INTERNAL_ERROR("HC_003", "Something went wrong");

    private final String code;
    private final String message;

    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
}