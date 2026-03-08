package com.example.demo.controller;


import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.WithdrawalRequestDto;
import com.example.demo.entity.WithdrawalRequest;
import com.example.demo.entity.User;

import com.example.demo.service.AuthService;
import com.example.demo.service.WithdrawalService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//
//@RestController
//@RequestMapping("/api/withdrawals")
//public class WithdrawalController {
//    @Autowired
//    private WithdrawalService withdrawalService;
//
//    @Autowired
//    private AuthService authService;
//
//    @GetMapping("/tutor")
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<List<WithdrawalRequest>> getWithdrawalRequestsByTutor(HttpServletRequest request) {
//        // Get the current user (tutor)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        List<WithdrawalRequest> requests = withdrawalService.getWithdrawalRequestsByTutor(currentUser.getId());
//        return ResponseEntity.ok(requests);
//    }
//
//    @GetMapping("/pending")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<List<WithdrawalRequest>> getPendingWithdrawalRequests() {
//        List<WithdrawalRequest> requests = withdrawalService.getPendingWithdrawalRequests();
//        return ResponseEntity.ok(requests);
//    }
//
//    @PostMapping
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<WithdrawalRequest> createWithdrawalRequest(
//            @Valid @RequestBody WithdrawalRequestDto withdrawalRequestDto,
//            HttpServletRequest request) {
//
//        // Get the current user (tutor)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        WithdrawalRequest request = withdrawalService.createWithdrawalRequest(withdrawalRequestDto, currentUser.getId());
//        return ResponseEntity.ok(request);
//    }
//
//    @PutMapping("/{id}/approve")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<WithdrawalRequest> approveWithdrawalRequest(
//            @PathVariable Long id,
//            HttpServletRequest request) {
//
//        // Get the current user (admin)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        WithdrawalRequest withdrawalRequest = withdrawalService.approveWithdrawalRequest(id, currentUser.getId());
//        return ResponseEntity.ok(withdrawalRequest);
//    }
//
//    @PutMapping("/{id}/reject")
//    @PreAuthorize("hasRole('ADMIN')")
//    public ResponseEntity<WithdrawalRequest> rejectWithdrawalRequest(
//            @PathVariable Long id,
//            @RequestParam String rejectionReason,
//            HttpServletRequest request) {
//
//        // Get the current user (admin)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        WithdrawalRequest withdrawalRequest = withdrawalService.rejectWithdrawalRequest(id, rejectionReason, currentUser.getId());
//        return ResponseEntity.ok(withdrawalRequest);
//    }
//}

@RestController
@RequestMapping("/api/withdrawals")
public class WithdrawalController {
    @Autowired
    private WithdrawalService withdrawalService;

    @Autowired
    private AuthService authService;

    @GetMapping("/tutor")
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<List<WithdrawalRequest>> getWithdrawalRequestsByTutor(HttpServletRequest request) {
        // Get the current user (tutor)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);
        List<WithdrawalRequest> requests = withdrawalService.getWithdrawalRequestsByTutor(currentUser.getId());
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<WithdrawalRequest>> getPendingWithdrawalRequests() {
        List<WithdrawalRequest> requests = withdrawalService.getPendingWithdrawalRequests();
        return ResponseEntity.ok(requests);
    }

//    @PostMapping
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<WithdrawalRequest> createWithdrawalRequest(
//            @Valid @RequestBody WithdrawalRequestDto withdrawalRequestDto,
//            HttpServletRequest request) {
//
//        // Get the current user (tutor)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Fix the variable name conflict
//        WithdrawalRequest withdrawalRequest = withdrawalService.createWithdrawalRequest(withdrawalRequestDto, currentUser.getId());
//        return ResponseEntity.ok(withdrawalRequest);
//    }

    @PostMapping
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<ApiResponse<WithdrawalRequest>> createWithdrawalRequest(
            @Valid @RequestBody WithdrawalRequestDto withdrawalRequestDto,
            HttpServletRequest request) {

        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        WithdrawalRequest withdrawalRequest =
                withdrawalService.createWithdrawalRequest(withdrawalRequestDto, currentUser.getId());

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Your withdrawal request has been sent to admin for approval",
                        withdrawalRequest
                )
        );
    }

    @PutMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<WithdrawalRequest> approveWithdrawalRequest(
            @PathVariable Long id,
            HttpServletRequest request) {

        // Get the current user (admin)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        WithdrawalRequest withdrawalRequest = withdrawalService.approveWithdrawalRequest(id, currentUser.getId());
        return ResponseEntity.ok(withdrawalRequest);
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<WithdrawalRequest> rejectWithdrawalRequest(
            @PathVariable Long id,
            @RequestParam String rejectionReason,
            HttpServletRequest request) {

        // Get the current user (admin)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        WithdrawalRequest withdrawalRequest = withdrawalService.rejectWithdrawalRequest(id, rejectionReason, currentUser.getId());
        return ResponseEntity.ok(withdrawalRequest);
    }
}