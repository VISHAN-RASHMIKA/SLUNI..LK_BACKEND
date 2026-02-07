package com.example.demo.controller;

import com.example.demo.dto.EnrollmentDto;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.User;

import com.example.demo.service.AuthService;
import com.example.demo.service.EnrollmentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private AuthService authService;

    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByStudent(HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(currentUser.getId());
        return ResponseEntity.ok(enrollments);
    }

    @GetMapping("/kuppi/{kuppiId}")
    @PreAuthorize("hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<Enrollment>> getEnrollmentsByKuppi(@PathVariable Long kuppiId) {
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByKuppi(kuppiId);
        return ResponseEntity.ok(enrollments);
    }

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Enrollment> createEnrollment(
            @Valid @RequestBody EnrollmentDto enrollmentDto,
            HttpServletRequest request) {

        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Set the student ID to the current user
        enrollmentDto.setStudentId(currentUser.getId());

        Enrollment enrollment = enrollmentService.createEnrollment(enrollmentDto);
        return ResponseEntity.ok(enrollment);
    }

    @GetMapping("/check/{kuppiId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Boolean> checkEnrollment(@PathVariable Long kuppiId, HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        boolean isEnrolled = enrollmentService.isStudentEnrolled(currentUser.getId(), kuppiId);
        return ResponseEntity.ok(isEnrolled);
    }
}

