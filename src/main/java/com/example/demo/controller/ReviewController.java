////package com.example.demo.controller;
////
////import com.example.demo.dto.ReviewDto;
////import com.example.demo.entity.Review;
////import com.example.demo.entity.User;
////
////import com.example.demo.service.AuthService;
////import com.example.demo.service.ReviewService;
////import jakarta.servlet.http.HttpServletRequest;
////import jakarta.validation.Valid;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.ResponseEntity;
////import org.springframework.security.access.prepost.PreAuthorize;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/reviews")
////public class ReviewController {
////    @Autowired
////    private ReviewService reviewService;
////
////    @Autowired
////    private AuthService authService;
////
////    @GetMapping("/kuppi/{kuppiId}")
////    public ResponseEntity<List<Review>> getReviewsByKuppi(@PathVariable Long kuppiId) {
////        List<Review> reviews = reviewService.getReviewsByKuppi(kuppiId);
////        return ResponseEntity.ok(reviews);
////    }
////
////    @GetMapping("/student")
////    @PreAuthorize("hasRole('STUDENT')")
////    public ResponseEntity<List<Review>> getReviewsByStudent(HttpServletRequest request) {
////        // Get the current user (student)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        List<Review> reviews = reviewService.getReviewsByStudent(currentUser.getId());
////        return ResponseEntity.ok(reviews);
////    }
////
////    @PostMapping
////    @PreAuthorize("hasRole('STUDENT')")
////    public ResponseEntity<Review> createReview(
////            @Valid @RequestBody ReviewDto reviewDto,
////            HttpServletRequest request) {
////
////        // Get the current user (student)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        Review review = reviewService.createReview(reviewDto, currentUser.getId());
////        return ResponseEntity.ok(review);
////    }
////
////    @PutMapping("/{id}")
////    @PreAuthorize("hasRole('STUDENT')")
////    public ResponseEntity<Review> updateReview(
////            @PathVariable Long id,
////            @Valid @RequestBody ReviewDto reviewDto,
////            HttpServletRequest request) {
////
////        // Get the current user (student)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        // Check if the review belongs to the current user
////        Review existingReview = reviewService.getReviewById(id);
////        if (!existingReview.getStudent().getId().equals(currentUser.getId())) {
////            throw new RuntimeException("You can only update your own reviews");
////        }
////
////        Review review = reviewService.updateReview(id, reviewDto);
////        return ResponseEntity.ok(review);
////    }
////
////    @DeleteMapping("/{id}")
////    @PreAuthorize("hasRole('STUDENT')")
////    public ResponseEntity<Void> deleteReview(@PathVariable Long id, HttpServletRequest request) {
////        // Get the current user (student)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        // Check if the review belongs to the current user
////        Review existingReview = reviewService.getReviewById(id);
////        if (!existingReview.getStudent().getId().equals(currentUser.getId())) {
////            throw new RuntimeException("You can only delete your own reviews");
////        }
////
////        reviewService.deleteReview(id);
////        return ResponseEntity.noContent().build();
////    }
////}
//
//// src/main/java/com/example/demo/controller/ReviewController.java (updated)
//package com.example.demo.controller;
//
//import com.example.demo.dto.ReviewDto;
//import com.example.demo.entity.Review;
//import com.example.demo.entity.User;
//import com.example.demo.service.AuthService;
//import com.example.demo.service.ReviewService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/reviews")
//public class ReviewController {
//    @Autowired
//    private ReviewService reviewService;
//
//    @Autowired
//    private AuthService authService;
//
//    @GetMapping("/kuppi/{kuppiId}")
//    public ResponseEntity<List<Review>> getReviewsByKuppi(@PathVariable Long kuppiId) {
//        List<Review> reviews = reviewService.getReviewsByKuppi(kuppiId);
//        return ResponseEntity.ok(reviews);
//    }
//
//    @GetMapping("/student")
//    @PreAuthorize("hasRole('STUDENT')")
//    public ResponseEntity<List<Review>> getReviewsByStudent(HttpServletRequest request) {
//        // Get the current user (student)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//        List<Review> reviews = reviewService.getReviewsByStudent(currentUser.getId());
//        return ResponseEntity.ok(reviews);
//    }
//
//    @GetMapping("/user/{kuppiId}")
//    @PreAuthorize("hasRole('STUDENT')")
//    public ResponseEntity<Review> getUserReviewForKuppi(@PathVariable Long kuppiId, HttpServletRequest request) {
//        // Get the current user (student)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//        Review review = reviewService.getUserReviewForKuppi(kuppiId, currentUser.getId());
//        return ResponseEntity.ok(review);
//    }
//
//    @PostMapping
//    @PreAuthorize("hasRole('STUDENT')")
//    public ResponseEntity<Review> createReview(
//            @Valid @RequestBody ReviewDto reviewDto,
//            HttpServletRequest request) {
//        // Get the current user (student)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//        Review review = reviewService.createReview(reviewDto, currentUser.getId());
//        return ResponseEntity.ok(review);
//    }
//
//    @PutMapping("/{id}")
//    @PreAuthorize("hasRole('STUDENT')")
//    public ResponseEntity<Review> updateReview(
//            @PathVariable Long id,
//            @Valid @RequestBody ReviewDto reviewDto,
//            HttpServletRequest request) {
//        // Get the current user (student)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Check if the review belongs to the current user
//        Review existingReview = reviewService.getReviewById(id);
//        if (!existingReview.getStudent().getId().equals(currentUser.getId())) {
//            throw new RuntimeException("You can only update your own reviews");
//        }
//
//        Review review = reviewService.updateReview(id, reviewDto);
//        return ResponseEntity.ok(review);
//    }
//
//    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('STUDENT')")
//    public ResponseEntity<Void> deleteReview(@PathVariable Long id, HttpServletRequest request) {
//        // Get the current user (student)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Check if the review belongs to the current user
//        Review existingReview = reviewService.getReviewById(id);
//        if (!existingReview.getStudent().getId().equals(currentUser.getId())) {
//            throw new RuntimeException("You can only delete your own reviews");
//        }
//
//        reviewService.deleteReview(id);
//        return ResponseEntity.noContent().build();
//    }
//}
//


// src/main/java/com/example/demo/controller/ReviewController.java (updated)
package com.example.demo.controller;

import com.example.demo.dto.ReviewDto;
import com.example.demo.entity.Review;
import com.example.demo.entity.User;
import com.example.demo.service.AuthService;
import com.example.demo.service.ReviewService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    @Autowired
    private ReviewService reviewService;

    @Autowired
    private AuthService authService;

    @GetMapping("/kuppi/{kuppiId}")
    public ResponseEntity<List<Review>> getReviewsByKuppi(@PathVariable Long kuppiId) {
        List<Review> reviews = reviewService.getReviewsByKuppi(kuppiId);
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<Review>> getReviewsByStudent(HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);
        List<Review> reviews = reviewService.getReviewsByStudent(currentUser.getId());
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/user/{kuppiId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Review> getUserReviewForKuppi(@PathVariable Long kuppiId, HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);
        Review review = reviewService.getUserReviewForKuppi(kuppiId, currentUser.getId());
        return ResponseEntity.ok(review);
    }

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Review> createReview(
            @Valid @RequestBody ReviewDto reviewDto,
            HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        try {
            Review review = reviewService.createReview(reviewDto, currentUser.getId());
            return ResponseEntity.ok(review);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("already reviewed")) {
                return ResponseEntity.badRequest().build();
            }
            throw e;
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Review> updateReview(
            @PathVariable Long id,
            @Valid @RequestBody ReviewDto reviewDto,
            HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Check if the review belongs to the current user
        Review existingReview = reviewService.getReviewById(id);
        if (!existingReview.getStudent().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only update your own reviews");
        }

        Review review = reviewService.updateReview(id, reviewDto);
        return ResponseEntity.ok(review);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id, HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Check if the review belongs to the current user
        Review existingReview = reviewService.getReviewById(id);
        if (!existingReview.getStudent().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only delete your own reviews");
        }

        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }
}