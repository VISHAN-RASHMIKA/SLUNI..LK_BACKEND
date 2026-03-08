package com.example.demo.service;

import com.example.demo.dto.WithdrawalRequestDto;
import com.example.demo.entity.Tutor;
import com.example.demo.entity.User;
import com.example.demo.entity.WithdrawalRequest;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WithdrawalRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
//
//@Service
//public class WithdrawalService {
//    @Autowired
//    private WithdrawalRequestRepository withdrawalRequestRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    public List<WithdrawalRequest> getWithdrawalRequestsByTutor(Long tutorId) {
//        User tutor = userRepository.findById(tutorId)
//                .orElseThrow(() -> new RuntimeException("Tutor not found"));
//        return withdrawalRequestRepository.findByTutor(tutor);
//    }
//
//    public List<WithdrawalRequest> getPendingWithdrawalRequests() {
//        return withdrawalRequestRepository.findByStatus(WithdrawalRequest.WithdrawalStatus.PENDING);
//    }
//
//    public WithdrawalRequest createWithdrawalRequest(WithdrawalRequestDto withdrawalRequestDto, Long tutorId) {
//        User tutor = userRepository.findById(tutorId)
//                .orElseThrow(() -> new RuntimeException("Tutor not found"));
//
//        // Check if tutor has sufficient balance
//        Tutor tutorEntity = (Tutor) tutor;
//        if (tutorEntity.getWalletBalance() < withdrawalRequestDto.getAmount()) {
//            throw new RuntimeException("Insufficient balance in wallet");
//        }
//
//        WithdrawalRequest request = new WithdrawalRequest();
//        request.setTutor(tutor);
//        request.setAmount(withdrawalRequestDto.getAmount());
//        request.setBankDetails(withdrawalRequestDto.getBankDetails());
//        request.setStatus(WithdrawalRequest.WithdrawalStatus.PENDING);
//
//        // Deduct from wallet (this is a simplified approach)
//        tutorEntity.setWalletBalance(tutorEntity.getWalletBalance() - withdrawalRequestDto.getAmount());
//        userRepository.save(tutorEntity);
//
//        return withdrawalRequestRepository.save(request);
//    }
//
//    public WithdrawalRequest approveWithdrawalRequest(Long id, Long adminId) {
//        WithdrawalRequest request = withdrawalRequestRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Withdrawal request not found"));
//
//        User admin = userRepository.findById(adminId)
//                .orElseThrow(() -> new RuntimeException("Admin not found"));
//
//        request.setStatus(WithdrawalRequest.WithdrawalStatus.APPROVED);
//        request.setProcessedAt(LocalDateTime.now());
//        request.setProcessedBy(admin);
//
//        return withdrawalRequestRepository.save(request);
//    }
//
//    public WithdrawalRequest rejectWithdrawalRequest(Long id, String rejectionReason, Long adminId) {
//        WithdrawalRequest request = withdrawalRequestRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Withdrawal request not found"));
//
//        User admin = userRepository.findById(adminId)
//                .orElseThrow(() -> new RuntimeException("Admin not found"));
//
//        // Refund to wallet
//        Tutor tutor = (Tutor) request.getTutor();
//        tutor.setWalletBalance(tutor.getWalletBalance() + request.getAmount());
//        userRepository.save(tutor);
//
//        request.setStatus(WithdrawalRequest.WithdrawalStatus.REJECTED);
//        request.setRejectionReason(rejectionReason);
//        request.setProcessedAt(LocalDateTime.now());
//        request.setProcessedBy(admin);
//
//        return withdrawalRequestRepository.save(request);
//    }
////}
//@Service
//public class WithdrawalService {
//
//    @Autowired private WithdrawalRequestRepository withdrawalRequestRepository;
//    @Autowired private UserRepository userRepository;
//
//    public List<WithdrawalRequest> getWithdrawalRequestsByTutor(Long tutorId) {
//        User tutor = userRepository.findById(tutorId)
//                .orElseThrow(() -> new RuntimeException("Tutor not found"));
//        return withdrawalRequestRepository.findByTutor(tutor);
//    }
//
//    public List<WithdrawalRequest> getPendingWithdrawalRequests() {
//        return withdrawalRequestRepository.findByStatus(WithdrawalRequest.WithdrawalStatus.PENDING);
//    }
//
//    @Transactional
//    public WithdrawalRequest createWithdrawalRequest(WithdrawalRequestDto dto, Long tutorId) {
//        Tutor tutor = (Tutor) userRepository.findById(tutorId)
//                .orElseThrow(() -> new RuntimeException("Tutor not found"));
//
//        if (tutor.getWalletBalance() < dto.getAmount()) {
//            throw new RuntimeException("Insufficient balance");
//        }
//
//        WithdrawalRequest request = new WithdrawalRequest();
//        request.setTutor(tutor);
//        request.setAmount(dto.getAmount());
//        request.setBankDetails(dto.getBankDetails());
//        request.setStatus(WithdrawalRequest.WithdrawalStatus.PENDING);
//
//        // IMPORTANT: Do NOT deduct here anymore!
//        // Deduction happens only on APPROVE
//
//        return withdrawalRequestRepository.save(request);
//    }
//
//    @Transactional
//    public WithdrawalRequest approveWithdrawalRequest(Long id, Long adminId) {
//        WithdrawalRequest request = withdrawalRequestRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Request not found"));
//
//        User admin = userRepository.findById(adminId)
//                .orElseThrow(() -> new RuntimeException("Admin not found"));
//
//        Tutor tutor = (Tutor) request.getTutor();
//
//        // Now deduct from wallet (only when approved)
//        if (tutor.getWalletBalance() < request.getAmount()) {
//            throw new RuntimeException("Tutor no longer has sufficient balance");
//        }
//
//        tutor.setWalletBalance(tutor.getWalletBalance() - request.getAmount());
//        userRepository.save(tutor);
//
//        request.setStatus(WithdrawalRequest.WithdrawalStatus.APPROVED);
//        request.setProcessedAt(LocalDateTime.now());
//        request.setProcessedBy(admin);
//
//        return withdrawalRequestRepository.save(request);
//    }
//
//    @Transactional
//    public WithdrawalRequest rejectWithdrawalRequest(Long id, String reason, Long adminId) {
//        WithdrawalRequest request = withdrawalRequestRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Request not found"));
//
//        User admin = userRepository.findById(adminId)
//                .orElseThrow(() -> new RuntimeException("Admin not found"));
//
//        request.setStatus(WithdrawalRequest.WithdrawalStatus.REJECTED);
//        request.setRejectionReason(reason);
//        request.setProcessedAt(LocalDateTime.now());
//        request.setProcessedBy(admin);
//
//        // No refund needed since we never deducted yet
//
//        return withdrawalRequestRepository.save(request);
//    }
//}


@Service
public class WithdrawalService {

    @Autowired
    private WithdrawalRequestRepository withdrawalRequestRepository;

    @Autowired
    private UserRepository userRepository;

    public List<WithdrawalRequest> getWithdrawalRequestsByTutor(Long tutorId) {
        User tutor = userRepository.findById(tutorId)
                .orElseThrow(() -> new RuntimeException("Tutor not found"));
        return withdrawalRequestRepository.findByTutor(tutor);
    }

    public List<WithdrawalRequest> getPendingWithdrawalRequests() {
        return withdrawalRequestRepository.findByStatus(WithdrawalRequest.WithdrawalStatus.PENDING);
    }

    @Transactional
    public WithdrawalRequest createWithdrawalRequest(WithdrawalRequestDto dto, Long tutorId) {
        Tutor tutor = (Tutor) userRepository.findById(tutorId)
                .orElseThrow(() -> new RuntimeException("Tutor not found"));

        // Convert dto.getAmount() (Double) → BigDecimal for comparison
        BigDecimal requestedAmount = dto.getAmount() != null
                ? BigDecimal.valueOf(dto.getAmount())
                : BigDecimal.ZERO;

        // Safe comparison: BigDecimal < BigDecimal
        if (tutor.getWalletBalance().compareTo(requestedAmount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        WithdrawalRequest request = new WithdrawalRequest();
        request.setTutor(tutor);
        request.setAmount(requestedAmount);               // store as BigDecimal
        request.setBankDetails(dto.getBankDetails());
        request.setStatus(WithdrawalRequest.WithdrawalStatus.PENDING);

        // IMPORTANT: Do NOT deduct here — deduction only on APPROVE
        return withdrawalRequestRepository.save(request);
    }

    @Transactional
    public WithdrawalRequest approveWithdrawalRequest(Long id, Long adminId) {
        WithdrawalRequest request = withdrawalRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        Tutor tutor = (Tutor) request.getTutor();

        // Safe check before deduction
        if (tutor.getWalletBalance().compareTo(request.getAmount()) < 0) {
            throw new RuntimeException("Tutor no longer has sufficient balance");
        }

        // Safe subtraction: BigDecimal - BigDecimal
        tutor.setWalletBalance(tutor.getWalletBalance().subtract(request.getAmount()));

        userRepository.save(tutor);

        request.setStatus(WithdrawalRequest.WithdrawalStatus.APPROVED);
        request.setProcessedAt(LocalDateTime.now());
        request.setProcessedBy(admin);

        return withdrawalRequestRepository.save(request);
    }

    @Transactional
    public WithdrawalRequest rejectWithdrawalRequest(Long id, String reason, Long adminId) {
        WithdrawalRequest request = withdrawalRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        request.setStatus(WithdrawalRequest.WithdrawalStatus.REJECTED);
        request.setRejectionReason(reason);
        request.setProcessedAt(LocalDateTime.now());
        request.setProcessedBy(admin);

        // No refund needed since we never deducted
        return withdrawalRequestRepository.save(request);
    }
}