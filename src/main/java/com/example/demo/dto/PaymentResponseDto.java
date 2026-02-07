package com.example.demo.dto;

// src/main/java/com/example/demo/dto/PaymentResponseDto.java

public class PaymentResponseDto {
    private boolean success;
    private String message;
    private Long enrollmentId;

    // Getters and setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(Long enrollmentId) {
        this.enrollmentId = enrollmentId;
    }
}
