//package com.example.demo.service;
//
//
//import com.example.demo.dto.EnrollmentDto;
//import com.example.demo.entity.Enrollment;
//import com.example.demo.entity.Kuppi;
//import com.example.demo.entity.Tutor;
//import com.example.demo.entity.User;
//import com.example.demo.repository.EnrollmentRepository;
//import com.example.demo.repository.KuppiRepository;
//import com.example.demo.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class EnrollmentService {
//    @Autowired
//    private EnrollmentRepository enrollmentRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private KuppiRepository kuppiRepository;
//
//    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
//        User student = userRepository.findById(studentId)
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//        return enrollmentRepository.findByStudent(student);
//    }
//
//    public List<Enrollment> getEnrollmentsByKuppi(Long kuppiId) {
//        Kuppi kuppi = kuppiRepository.findById(kuppiId)
//                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
//        return enrollmentRepository.findByKuppi(kuppi);
//    }
//
////    public Enrollment createEnrollment(EnrollmentDto enrollmentDto) {
////        User student = userRepository.findById(enrollmentDto.getStudentId())
////                .orElseThrow(() -> new RuntimeException("Student not found"));
////
////        Kuppi kuppi = kuppiRepository.findById(enrollmentDto.getKuppiId())
////                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
////
////        // Check if already enrolled and not expired
////        if (enrollmentRepository.existsByStudentAndKuppiAndExpiryDateAfter(student, kuppi, LocalDateTime.now())) {
////            throw new RuntimeException("Student is already enrolled in this Kuppi");
////        }
////
////        Enrollment enrollment = new Enrollment();
////        enrollment.setStudent(student);
////        enrollment.setKuppi(kuppi);
////        enrollment.setEnrollmentDate(LocalDateTime.now());
////        enrollment.setExpiryDate(LocalDateTime.now().plusMonths(3)); // 3 months access
////        enrollment.setPaymentAmount(kuppi.getPrice());
////        enrollment.setPaymentId(enrollmentDto.getPaymentId());
////
////        return enrollmentRepository.save(enrollment);
////    }
//
//    public boolean isStudentEnrolled(Long studentId, Long kuppiId) {
//        User student = userRepository.findById(studentId)
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//
//        Kuppi kuppi = kuppiRepository.findById(kuppiId)
//                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
//
//        return enrollmentRepository.existsByStudentAndKuppiAndExpiryDateAfter(student, kuppi, LocalDateTime.now());
//    }
//
//    // File: EnrollmentService.java
//    @Transactional  // ← Add this annotation (very important!)
//    public Enrollment createEnrollment(EnrollmentDto enrollmentDto) {
//        User student = userRepository.findById(enrollmentDto.getStudentId())
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//
//        Kuppi kuppi = kuppiRepository.findById(enrollmentDto.getKuppiId())
//                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
//
//        // Prevent duplicate active enrollment
//        if (enrollmentRepository.existsByStudentAndKuppiAndExpiryDateAfter(
//                student, kuppi, LocalDateTime.now())) {
//            throw new RuntimeException("Student is already enrolled in this Kuppi");
//        }
//
//        // ────────────────────────────────────────────────────────────────
//        // VERY IMPORTANT: CREDIT THE TUTOR'S WALLET HERE
//        // ────────────────────────────────────────────────────────────────
//
//        // Get the tutor who owns this Kuppi
//        Tutor tutor = (Tutor) kuppi.getTutor();  // ← assumes Kuppi has Tutor tutor field
//
//        // Calculate how much tutor should earn
//        BigDecimal price = BigDecimal.valueOf(kuppi.getPrice());  // better to use BigDecimal
//
//        // For now: tutor gets 100% (you can later take 10-20% platform fee)
//        BigDecimal tutorEarnings = price;  // or price.multiply(new BigDecimal("0.80"))
//
//        // Add money to tutor's wallet
//        tutor.setWalletBalance(tutor.getWalletBalance().add(tutorEarnings));
//
//        // Save the updated tutor (this updates wallet_balance in database)
//        userRepository.save(tutor);
//
//        // ────────────────────────────────────────────────────────────────
//        // Rest of your original code (create enrollment record)
//        // ────────────────────────────────────────────────────────────────
//
//        Enrollment enrollment = new Enrollment();
//        enrollment.setStudent(student);
//        enrollment.setKuppi(kuppi);
//        enrollment.setEnrollmentDate(LocalDateTime.now());
//        enrollment.setExpiryDate(LocalDateTime.now().plusMonths(3));
//        enrollment.setPaymentAmount(kuppi.getPrice());
//        enrollment.setPaymentId(enrollmentDto.getPaymentId());
//
//        return enrollmentRepository.save(enrollment);
//    }
//}
//


package com.example.demo.service;

import com.example.demo.dto.EnrollmentDto;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Kuppi;
import com.example.demo.entity.Tutor;
import com.example.demo.entity.User;
import com.example.demo.repository.EnrollmentRepository;
import com.example.demo.repository.KuppiRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KuppiRepository kuppiRepository;

    public List<Enrollment> getEnrollmentsByStudent(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return enrollmentRepository.findByStudent(student);
    }

    public List<Enrollment> getEnrollmentsByKuppi(Long kuppiId) {
        Kuppi kuppi = kuppiRepository.findById(kuppiId)
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
        return enrollmentRepository.findByKuppi(kuppi);
    }

    public boolean isStudentEnrolled(Long studentId, Long kuppiId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Kuppi kuppi = kuppiRepository.findById(kuppiId)
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));

        return enrollmentRepository.existsByStudentAndKuppiAndExpiryDateAfter(
                student, kuppi, LocalDateTime.now());
    }

//    @Transactional
//    public Enrollment createEnrollment(EnrollmentDto enrollmentDto) {
//        User student = userRepository.findById(enrollmentDto.getStudentId())
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//
//        Kuppi kuppi = kuppiRepository.findById(enrollmentDto.getKuppiId())
//                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
//
//        // Prevent duplicate active enrollment
//        if (enrollmentRepository.existsByStudentAndKuppiAndExpiryDateAfter(
//                student, kuppi, LocalDateTime.now())) {
//            throw new RuntimeException("Student is already enrolled in this Kuppi");
//        }
//
//        // ────────────────────────────────────────────────
//        // CREDIT THE TUTOR'S WALLET (quick fix using double)
//        // ────────────────────────────────────────────────
//        Tutor tutor = (Tutor) kuppi.getTutor();  // must have Tutor tutor in Kuppi entity
//
//        double price = kuppi.getPrice();
//        double tutorEarnings = price; // full amount (change to price * 0.8 later if needed)
//
//        // Add using normal + operator (works with double)
//        tutor.setWalletBalance(tutor.getWalletBalance() + tutorEarnings);
//
//        // Save updated tutor balance to database
//        userRepository.save(tutor);
//
//        // ────────────────────────────────────────────────
//        // Create enrollment record (your original logic)
//        // ────────────────────────────────────────────────
//        Enrollment enrollment = new Enrollment();
//        enrollment.setStudent(student);
//        enrollment.setKuppi(kuppi);
//        enrollment.setEnrollmentDate(LocalDateTime.now());
//        enrollment.setExpiryDate(LocalDateTime.now().plusMonths(3));
//        enrollment.setPaymentAmount(kuppi.getPrice());
//        enrollment.setPaymentId(enrollmentDto.getPaymentId());
//
//        return enrollmentRepository.save(enrollment);
//    }

//    @Transactional
//    public Enrollment createEnrollment(EnrollmentDto enrollmentDto) {
//        User student = userRepository.findById(enrollmentDto.getStudentId())
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//
//        Kuppi kuppi = kuppiRepository.findById(enrollmentDto.getKuppiId())
//                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
//
//        // Prevent duplicate active enrollment
//        if (enrollmentRepository.existsByStudentAndKuppiAndExpiryDateAfter(
//                student, kuppi, LocalDateTime.now())) {
//            throw new RuntimeException("Student is already enrolled in this Kuppi");
//        }
//
//        // ────────────────────────────────────────────────
//        // CREDIT THE TUTOR'S WALLET (using BigDecimal – safe for money)
//        // ────────────────────────────────────────────────
//        Tutor tutor = (Tutor) kuppi.getTutor();
//
//        BigDecimal price = kuppi.getPrice();
//        BigDecimal tutorEarnings = price; // full amount – later you can do: price.multiply(new BigDecimal("0.80"))
//
//        // Add earnings safely
//        tutor.setWalletBalance(tutor.getWalletBalance().add(tutorEarnings));
//
//        // Save updated tutor
//        userRepository.save(tutor);
//
//        // ────────────────────────────────────────────────
//        // Create enrollment record
//        // ────────────────────────────────────────────────
//        Enrollment enrollment = new Enrollment();
//        enrollment.setStudent(student);
//        enrollment.setKuppi(kuppi);
//        enrollment.setEnrollmentDate(LocalDateTime.now());
//        enrollment.setExpiryDate(LocalDateTime.now().plusMonths(3));
//        enrollment.setPaymentAmount(kuppi.getPrice());          // ← now BigDecimal → BigDecimal = OK
//        enrollment.setPaymentId(enrollmentDto.getPaymentId());
//
//        return enrollmentRepository.save(enrollment);
//    }

    @Transactional
    public Enrollment createEnrollment(EnrollmentDto enrollmentDto) {
        User student = userRepository.findById(enrollmentDto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Kuppi kuppi = kuppiRepository.findById(enrollmentDto.getKuppiId())
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));

        // Prevent duplicate active enrollment
        if (enrollmentRepository.existsByStudentAndKuppiAndExpiryDateAfter(
                student, kuppi, LocalDateTime.now())) {
            throw new RuntimeException("Student is already enrolled in this Kuppi");
        }

        // ────────────────────────────────────────────────────────────────
        // CREDIT THE TUTOR'S WALLET (this fixes the issue forever!)
        // ────────────────────────────────────────────────────────────────
        Tutor tutor = (Tutor) kuppi.getTutor();  // Make sure Kuppi has Tutor tutor field!

        BigDecimal price = kuppi.getPrice();

        // Tutor gets 100% (no platform fee yet)
        BigDecimal tutorEarnings = price;

        // Optional: 10% platform fee (uncomment later if needed)
        // BigDecimal platformFee = price.multiply(new BigDecimal("0.10"));
        // BigDecimal tutorEarnings = price.subtract(platformFee);

        // Add earnings safely
        tutor.setWalletBalance(tutor.getWalletBalance().add(tutorEarnings));
        userRepository.save(tutor);  // ← This saves the updated wallet balance!

        // ────────────────────────────────────────────────────────────────
        // Create the enrollment record
        // ────────────────────────────────────────────────────────────────
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setKuppi(kuppi);
        enrollment.setEnrollmentDate(LocalDateTime.now());
        enrollment.setExpiryDate(LocalDateTime.now().plusMonths(3));
        enrollment.setPaymentAmount(price);
        enrollment.setPaymentId(enrollmentDto.getPaymentId());

        return enrollmentRepository.save(enrollment);
    }
}