//package com.example.demo.controller;
//
//// src/main/java/com/example/demo/controller/PaymentController.java
//
//import com.example.demo.dto.EnrollmentDto;
//import com.example.demo.dto.PaymentRequestDto;
//import com.example.demo.dto.PaymentResponseDto;
//import com.example.demo.entity.Enrollment;
//import com.example.demo.entity.User;
//import com.example.demo.service.AuthService;
//import com.example.demo.service.EnrollmentService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/payment")
//public class PaymentController {
//
//    @Autowired
//    private EnrollmentService enrollmentService;
//
//    @Autowired
//    private AuthService authService;
//
//    @PostMapping("/process")
//    @PreAuthorize("hasRole('STUDENT')")
//    public ResponseEntity<PaymentResponseDto> processPayment(
//            @Valid @RequestBody PaymentRequestDto paymentRequest,
//            HttpServletRequest request) {
//
//        // Get the current user (student)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Create enrollment (this is a mock payment, so we directly create the enrollment)
//        EnrollmentDto enrollmentDto = new EnrollmentDto();
//        enrollmentDto.setKuppiId(paymentRequest.getKuppiId());
//        enrollmentDto.setPaymentId("MOCK_PAYMENT_" + System.currentTimeMillis());
//
//        try {
//            Enrollment enrollment = enrollmentService.createEnrollment(enrollmentDto);
//
//            PaymentResponseDto response = new PaymentResponseDto();
//            response.setSuccess(true);
//            response.setMessage("Payment successful! You now have access to this kuppi.");
//            response.setEnrollmentId(enrollment.getId());
//
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            PaymentResponseDto response = new PaymentResponseDto();
//            response.setSuccess(false);
//            response.setMessage("Payment failed: " + e.getMessage());
//
//            return ResponseEntity.badRequest().body(response);
//        }
//    }
//}


// src/main/java/com/example/demo/controller/PaymentController.java
package com.example.demo.controller;

import com.example.demo.dto.EnrollmentDto;
import com.example.demo.dto.PaymentRequestDto;
import com.example.demo.dto.PaymentResponseDto;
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

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private AuthService authService;

    @PostMapping("/process")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<PaymentResponseDto> processPayment(
            @Valid @RequestBody PaymentRequestDto paymentRequest,
            HttpServletRequest request) {

        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Create enrollment (this is a mock payment, so we directly create the enrollment)
        EnrollmentDto enrollmentDto = new EnrollmentDto();
        enrollmentDto.setKuppiId(paymentRequest.getKuppiId());
        enrollmentDto.setStudentId(currentUser.getId()); // This was missing!
        enrollmentDto.setPaymentId("MOCK_PAYMENT_" + System.currentTimeMillis());

        try {
            Enrollment enrollment = enrollmentService.createEnrollment(enrollmentDto);

            PaymentResponseDto response = new PaymentResponseDto();
            response.setSuccess(true);
            response.setMessage("Payment successful! You now have access to this kuppi.");
            response.setEnrollmentId(enrollment.getId());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            PaymentResponseDto response = new PaymentResponseDto();
            response.setSuccess(false);
            response.setMessage("Payment failed: " + e.getMessage());

            return ResponseEntity.badRequest().body(response);
        }
    }
}