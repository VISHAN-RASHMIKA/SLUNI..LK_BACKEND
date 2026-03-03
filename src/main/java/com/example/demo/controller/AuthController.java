//package com.example.demo.controller;
//
//import com.example.demo.dto.*;
//import com.example.demo.entity.Role;
//import com.example.demo.entity.Tutor;
//import com.example.demo.entity.User;
//import com.example.demo.service.AuthService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
////@RestController
////@RequestMapping("/api/auth")
////public class AuthController {
////
////    @Autowired
////    private AuthService authService;
////
////    @PostMapping("/register")
////    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
////        AuthResponse response = authService.register(request);
////        return ResponseEntity.ok(response);
////    }
////
////    @PostMapping("/login")
////    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
////        AuthResponse response = authService.login(request);
////        return ResponseEntity.ok(response);
////    }
////}
//
////@RestController
////@RequestMapping("/api/auth")
////public class AuthController {
////    @Autowired
////    private AuthService authService;
////
////    @PostMapping("/register")
////    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
////        AuthResponse response = authService.register(request);
////        return ResponseEntity.ok(response);
////    }
////
////    @PostMapping("/login")
////    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
////        AuthResponse response = authService.login(request);
////        return ResponseEntity.ok(response);
////    }
////
////    @PostMapping("/apply-tutor")
////    public ResponseEntity<String> applyToBecomeTutor(@Valid @RequestBody TutorApplicationRequest request) {
////        authService.applyToBecomeTutor(request);
////        return ResponseEntity.ok("Tutor application submitted successfully. It will be reviewed by an admin.");
////    }
////
////    @PostMapping("/upgrade-to-tutor")
////    @PreAuthorize("hasRole('STUDENT')")
////    public ResponseEntity<String> upgradeToTutor(
////            @Valid @RequestBody TutorUpgradeRequest request,
////            HttpServletRequest httpRequest) {
////
////        String token = httpRequest.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        authService.upgradeStudentToTutor(currentUser.getId(), request);
////
////        return ResponseEntity.ok("Tutor application submitted successfully. Waiting for admin approval.");
////    }
////}
//
//
////@RestController
////@RequestMapping("/api/auth")
////public class AuthController {
////
////    @Autowired
////    private AuthService authService;
////
////    @PostMapping("/register")
////    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
////        AuthResponse response = authService.register(request);
////        return ResponseEntity.ok(response);
////    }
////
////    @PostMapping("/login")
////    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
////        AuthResponse response = authService.login(request);
////        return ResponseEntity.ok(response);
////    }
////
////    @PostMapping("/upgrade-to-tutor")
////    @PreAuthorize("hasRole('STUDENT')")
////    public ResponseEntity<String> upgradeToTutor(
////            @Valid @RequestBody TutorUpgradeRequest request,
////            HttpServletRequest httpRequest) {
////
////        String token = httpRequest.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        authService.upgradeStudentToTutor(currentUser.getId(), request);
////
////        return ResponseEntity.ok("Tutor application submitted successfully. Waiting for admin approval.");
////    }
////}
//
//// src/main/java/com/example/demo/controller/AuthController.java
//
//import com.example.demo.dto.*;
//import com.example.demo.entity.User;
//import com.example.demo.service.AuthService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//    @Autowired
//    private AuthService authService;
//
//    @PostMapping("/register")
//    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
//        AuthResponse response = authService.register(request);
//        return ResponseEntity.ok(response);
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
//        AuthResponse response = authService.login(request);
//        return ResponseEntity.ok(response);
//    }
//
//    @PostMapping("/apply-tutor")
//    public ResponseEntity<String> applyToBecomeTutor(@Valid @RequestBody TutorApplicationRequest request) {
//        authService.applyToBecomeTutor(request);
//        return ResponseEntity.ok("Tutor application submitted successfully. It will be reviewed by an admin.");
//    }
//
//    @PostMapping("/upgrade-to-tutor")
//    @PreAuthorize("hasRole('STUDENT')")
//    public ResponseEntity<String> upgradeToTutor(
//            @Valid @RequestBody TutorUpgradeRequest request,
//            HttpServletRequest httpRequest) {
//
//        String token = httpRequest.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        authService.upgradeStudentToTutor(currentUser.getId(), request);
//
//        return ResponseEntity.ok("Tutor application submitted successfully. Waiting for admin approval.");
//    }
//
//    // src/main/java/com/example/demo/controller/AuthController.java
//    @GetMapping("/tutor/academic-info")
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<Map<String, Object>> getTutorAcademicInfo(HttpServletRequest request) {
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        if (currentUser.getRole() != Role.TUTOR) {
//            throw new RuntimeException("User is not a tutor");
//        }
//
//        Tutor tutor = (Tutor) currentUser;
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("university", tutor.getUniversity());
//        response.put("department", tutor.getDepartment());
//        response.put("degree", tutor.getDegree());
//        response.put("academicYear", tutor.getAcademicYear());
//
//        return ResponseEntity.ok(response);
//    }
//
//}

package com.example.demo.controller;

import com.example.demo.dto.*;
import com.example.demo.entity.Role;
import com.example.demo.entity.Tutor;
import com.example.demo.entity.User;
import com.example.demo.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/apply-tutor")
    public ResponseEntity<String> applyToBecomeTutor(@Valid @RequestBody TutorApplicationRequest request) {
        authService.applyToBecomeTutor(request);
        return ResponseEntity.ok("Tutor application submitted successfully. It will be reviewed by an admin.");
    }

    @PostMapping(value = "/upgrade-to-tutor", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<String> upgradeToTutor(
            @RequestParam("qualifications") String qualifications,
            @RequestParam("expertiseSubjects") String expertiseSubjects,
            @RequestPart(value = "certificates", required = false) List<MultipartFile> certificates,
            HttpServletRequest httpRequest) throws IOException {

        String token = httpRequest.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        TutorUpgradeRequest request = new TutorUpgradeRequest();
        request.setQualifications(qualifications);
        request.setExpertiseSubjects(expertiseSubjects);
        request.setCertificates(certificates);

        authService.upgradeStudentToTutor(currentUser.getId(), request);

        return ResponseEntity.ok("Tutor application submitted successfully. Waiting for admin approval.");
    }

    @GetMapping("/tutor/academic-info")
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<Map<String, Object>> getTutorAcademicInfo(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        if (currentUser.getRole() != Role.TUTOR) {
            throw new RuntimeException("User is not a tutor");
        }

        Tutor tutor = (Tutor) currentUser;

        Map<String, Object> response = new HashMap<>();
        response.put("university", tutor.getUniversity());
        response.put("department", tutor.getDepartment());
        response.put("degree", tutor.getDegree());
        response.put("academicYear", tutor.getAcademicYear());

        return ResponseEntity.ok(response);
    }
}