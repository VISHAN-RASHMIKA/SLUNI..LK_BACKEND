////package com.example.demo.service;
////
////import com.example.demo.entity.Kuppi;
////import com.example.demo.entity.Tutor;
////import com.example.demo.entity.User;
////import com.example.demo.repository.EnrollmentRepository;
////import com.example.demo.repository.KuppiRepository;
////import com.example.demo.repository.UserRepository;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.stereotype.Service;
////
////import java.math.BigDecimal;
////import java.util.HashMap;
////import java.util.List;
////import java.util.Map;
////import java.util.stream.Collectors;
////
////@Service
////public class TutorDashboardService {
////    @Autowired
////    private UserRepository userRepository;
////
////    @Autowired
////    private KuppiRepository kuppiRepository;
////
////    @Autowired
////    private EnrollmentRepository enrollmentRepository;
////
//////    public Map<String, Object> getTutorDashboardData(Long tutorId) {
//////        User user = userRepository.findById(tutorId)
//////                .orElseThrow(() -> new RuntimeException("Tutor not found"));
//////
//////        Tutor tutor = (Tutor) user;
//////
//////        // Get all kuppis by this tutor
//////        List<Kuppi> kuppis = kuppiRepository.findByTutor(tutor);
//////
//////        // Calculate total enrollments and revenue
//////        int totalEnrollments = 0;
//////        double totalRevenue = 0.0;
//////
//////        Map<String, Integer> enrollmentsByKuppi = new HashMap<>();
//////        Map<String, Double> revenueByKuppi = new HashMap<>();
//////
//////        for (Kuppi kuppi : kuppis) {
//////            int enrollments = enrollmentRepository.findByKuppi(kuppi).size();
//////            double revenue = enrollments * kuppi.getPrice();
//////
//////            totalEnrollments += enrollments;
//////            totalRevenue += revenue;
//////
//////            enrollmentsByKuppi.put(kuppi.getTitle(), enrollments);
//////            revenueByKuppi.put(kuppi.getTitle(), revenue);
//////        }
//////
//////        // Create result map
//////        Map<String, Object> result = new HashMap<>();
//////        result.put("walletBalance", tutor.getWalletBalance());
//////        result.put("totalEnrollments", totalEnrollments);
//////        result.put("totalRevenue", totalRevenue);
//////        result.put("enrollmentsByKuppi", enrollmentsByKuppi);
//////        result.put("revenueByKuppi", revenueByKuppi);
//////        result.put("kuppis", kuppis.stream()
//////                .map(k -> {
//////                    Map<String, Object> kuppiData = new HashMap<>();
//////                    kuppiData.put("id", k.getId());
//////                    kuppiData.put("title", k.getTitle());
//////                    kuppiData.put("status", k.getStatus());
//////                    kuppiData.put("price", k.getPrice());
//////                    kuppiData.put("enrollments", enrollmentRepository.findByKuppi(k).size());
//////                    return kuppiData;
//////                })
//////                .collect(Collectors.toList()));
//////
//////        return result;
//////    }
////
////
////    public Map<String, Object> getTutorDashboardData(Long tutorId) {
////        User user = userRepository.findById(tutorId)
////                .orElseThrow(() -> new RuntimeException("Tutor not found"));
////
////        Tutor tutor = (Tutor) user;
////
////        // Get all kuppis by this tutor
////        List<Kuppi> kuppis = kuppiRepository.findByTutor(tutor);
////
////        // Use BigDecimal for money calculations
////        BigDecimal totalRevenue = BigDecimal.ZERO;
////        int totalEnrollments = 0;
////
////        Map<String, Integer> enrollmentsByKuppi = new HashMap<>();
////        Map<String, BigDecimal> revenueByKuppi = new HashMap<>();
////
////        for (Kuppi kuppi : kuppis) {
////            int enrollments = enrollmentRepository.findByKuppi(kuppi).size();
////
////            // Correct multiplication
////            BigDecimal revenue = BigDecimal.valueOf(enrollments).multiply(kuppi.getPrice());
////
////            totalEnrollments += enrollments;
////            totalRevenue = totalRevenue.add(revenue);
////
////            enrollmentsByKuppi.put(kuppi.getTitle(), enrollments);
////            revenueByKuppi.put(kuppi.getTitle(), revenue);
////        }
////
////        // Create result map
////        Map<String, Object> result = new HashMap<>();
////        result.put("walletBalance", tutor.getWalletBalance());
////        result.put("totalEnrollments", totalEnrollments);
////        result.put("totalRevenue", totalRevenue);                // now BigDecimal
////        result.put("enrollmentsByKuppi", enrollmentsByKuppi);
////        result.put("revenueByKuppi", revenueByKuppi);
////        result.put("kuppis", kuppis.stream()
////                .map(k -> {
////                    Map<String, Object> kuppiData = new HashMap<>();
////                    kuppiData.put("id", k.getId());
////                    kuppiData.put("title", k.getTitle());
////                    kuppiData.put("status", k.getStatus());
////                    kuppiData.put("price", k.getPrice());
////                    kuppiData.put("enrollments", enrollmentRepository.findByKuppi(k).size());
////                    return kuppiData;
////                })
////                .collect(Collectors.toList()));
////
////        return result;
////    }
////}
//
//
//package com.example.demo.service;
//
//import com.example.demo.entity.Kuppi;
//import com.example.demo.entity.Tutor;
//import com.example.demo.entity.User;
//import com.example.demo.repository.EnrollmentRepository;
//import com.example.demo.repository.KuppiRepository;
//import com.example.demo.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.math.BigDecimal;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Service
//public class TutorDashboardService {
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private KuppiRepository kuppiRepository;
//
//    @Autowired
//    private EnrollmentRepository enrollmentRepository;
//
//    public Map<String, Object> getTutorDashboardData(Long tutorId) {
//        User user = userRepository.findById(tutorId)
//                .orElseThrow(() -> new RuntimeException("Tutor not found"));
//
//        Tutor tutor = (Tutor) user;
//
//        // Get all kuppis by this tutor
//        List<Kuppi> kuppis = kuppiRepository.findByTutor(tutor);
//
//        // Use BigDecimal for money calculations
//        BigDecimal totalRevenue = BigDecimal.ZERO;
//        int totalEnrollments = 0;
//
//        Map<String, Integer> enrollmentsByKuppi = new HashMap<>();
//        Map<String, BigDecimal> revenueByKuppi = new HashMap<>();
//
//        for (Kuppi kuppi : kuppis) {
//            int enrollments = enrollmentRepository.findByKuppi(kuppi).size();
//
//            // Correct multiplication
//            BigDecimal revenue = BigDecimal.valueOf(enrollments).multiply(kuppi.getPrice());
//
//            totalEnrollments += enrollments;
//            totalRevenue = totalRevenue.add(revenue);
//
//            enrollmentsByKuppi.put(kuppi.getTitle(), enrollments);
//            revenueByKuppi.put(kuppi.getTitle(), revenue);
//        }
//
//        // Create result map
//        Map<String, Object> result = new HashMap<>();
//        result.put("walletBalance", tutor.getWalletBalance());
//        result.put("totalEnrollments", totalEnrollments);
//        result.put("totalRevenue", totalRevenue);                // now BigDecimal
//        result.put("enrollmentsByKuppi", enrollmentsByKuppi);
//        result.put("revenueByKuppi", revenueByKuppi);
//        result.put("kuppis", kuppis.stream()
//                .map(k -> {
//                    Map<String, Object> kuppiData = new HashMap<>();
//                    kuppiData.put("id", k.getId());
//                    kuppiData.put("title", k.getTitle());
//                    kuppiData.put("status", k.getStatus());
//                    kuppiData.put("price", k.getPrice());
//                    kuppiData.put("enrollments", enrollmentRepository.findByKuppi(k).size());
//                    // FIX: Add imageUrl to the response
//                    kuppiData.put("imageUrl", k.getImageUrl());
//                    return kuppiData;
//                })
//                .collect(Collectors.toList()));
//
//        return result;
//    }
//}

package com.example.demo.service;

import com.example.demo.dto.KuppiResponseDto;
import com.example.demo.entity.Kuppi;
import com.example.demo.entity.Tutor;
import com.example.demo.entity.User;
import com.example.demo.repository.EnrollmentRepository;
import com.example.demo.repository.KuppiRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TutorDashboardService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KuppiRepository kuppiRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private KuppiService kuppiService; // Add this to use mapToDto

    public Map<String, Object> getTutorDashboardData(Long tutorId) {
        User user = userRepository.findById(tutorId)
                .orElseThrow(() -> new RuntimeException("Tutor not found"));

        Tutor tutor = (Tutor) user;

        // Get all kuppis by this tutor
        List<Kuppi> kuppis = kuppiRepository.findByTutor(tutor);

        // Use BigDecimal for money calculations
        BigDecimal totalRevenue = BigDecimal.ZERO;
        int totalEnrollments = 0;

        Map<String, Integer> enrollmentsByKuppi = new HashMap<>();
        Map<String, BigDecimal> revenueByKuppi = new HashMap<>();

        for (Kuppi kuppi : kuppis) {
            int enrollments = enrollmentRepository.findByKuppi(kuppi).size();

            // Correct multiplication
            BigDecimal revenue = BigDecimal.valueOf(enrollments).multiply(kuppi.getPrice());

            totalEnrollments += enrollments;
            totalRevenue = totalRevenue.add(revenue);

            enrollmentsByKuppi.put(kuppi.getTitle(), enrollments);
            revenueByKuppi.put(kuppi.getTitle(), revenue);
        }

        // Create result map
        Map<String, Object> result = new HashMap<>();
        result.put("walletBalance", tutor.getWalletBalance());
        result.put("totalEnrollments", totalEnrollments);
        result.put("totalRevenue", totalRevenue);
        result.put("enrollmentsByKuppi", enrollmentsByKuppi);
        result.put("revenueByKuppi", revenueByKuppi);

        // IMPORTANT FIX: Use KuppiService.mapToDto() to get kuppis with ALL rating fields
        List<KuppiResponseDto> kuppiDtos = kuppis.stream()
                .map(kuppiService::mapToDto) // This will include averageRating, ratingCount, ratingStars, etc.
                .collect(Collectors.toList());

        result.put("kuppis", kuppiDtos);

        return result;
    }
}