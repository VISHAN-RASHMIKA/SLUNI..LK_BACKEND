package com.example.demo.controller;


import com.example.demo.entity.User;
import com.example.demo.service.AuthService;
import com.example.demo.service.TutorDashboardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/tutor/dashboard")
@PreAuthorize("hasRole('TUTOR')")
public class TutorDashboardController {
    @Autowired
    private TutorDashboardService tutorDashboardService;

    @Autowired
    private AuthService authService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getTutorDashboardData(HttpServletRequest request) {
        // Get the current user (tutor)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        Map<String, Object> dashboardData = tutorDashboardService.getTutorDashboardData(currentUser.getId());
        return ResponseEntity.ok(dashboardData);
    }
}
