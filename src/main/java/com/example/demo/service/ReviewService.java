////package com.example.demo.service;
////
////import com.example.demo.dto.ReviewDto;
////import com.example.demo.entity.Kuppi;
////import com.example.demo.entity.Review;
////import com.example.demo.entity.User;
////import com.example.demo.repository.KuppiRepository;
////import com.example.demo.repository.ReviewRepository;
////import com.example.demo.repository.UserRepository;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.stereotype.Service;
////
////import java.util.List;
////
////@Service
////public class ReviewService {
////    @Autowired
////    private ReviewRepository reviewRepository;
////
////    @Autowired
////    private UserRepository userRepository;
////
////    @Autowired
////    private KuppiRepository kuppiRepository;
////
////    @Autowired
////    private EnrollmentService enrollmentService;
////
////    public List<Review> getReviewsByKuppi(Long kuppiId) {
////        Kuppi kuppi = kuppiRepository.findById(kuppiId)
////                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
////        return reviewRepository.findByKuppi(kuppi);
////    }
////    // Add this method to get review by ID
////    public Review getReviewById(Long id) {
////        return reviewRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
////    }
////
////    public List<Review> getReviewsByStudent(Long studentId) {
////        User student = userRepository.findById(studentId)
////                .orElseThrow(() -> new RuntimeException("Student not found"));
////        return reviewRepository.findByStudent(student);
////    }
////
////    public Review createReview(ReviewDto reviewDto, Long studentId) {
////        User student = userRepository.findById(studentId)
////                .orElseThrow(() -> new RuntimeException("Student not found"));
////
////        Kuppi kuppi = kuppiRepository.findById(reviewDto.getKuppiId())
////                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
////
////        // Check if student is enrolled in the kuppi
////        if (!enrollmentService.isStudentEnrolled(studentId, reviewDto.getKuppiId())) {
////            throw new RuntimeException("Student must be enrolled in the Kuppi to leave a review");
////        }
////
////        // Check if student has already reviewed this kuppi
////        if (reviewRepository.existsByStudentAndKuppi(student, kuppi)) {
////            throw new RuntimeException("Student has already reviewed this Kuppi");
////        }
////
////        Review review = new Review();
////        review.setStudent(student);
////        review.setKuppi(kuppi);
////        review.setRating(reviewDto.getRating());
////        review.setComment(reviewDto.getComment());
////
////        return reviewRepository.save(review);
////    }
////
////    public Review updateReview(Long id, ReviewDto reviewDto) {
////        Review review = reviewRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("Review not found"));
////
////        review.setRating(reviewDto.getRating());
////        review.setComment(reviewDto.getComment());
////
////        return reviewRepository.save(review);
////    }
////
////    public void deleteReview(Long id) {
////        Review review = reviewRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("Review not found"));
////        reviewRepository.delete(review);
////    }
////}
////
//
//
//// src/main/java/com/example/demo/service/ReviewService.java (updated)
//package com.example.demo.service;
//
//import com.example.demo.dto.ReviewDto;
//import com.example.demo.entity.Kuppi;
//import com.example.demo.entity.Review;
//import com.example.demo.entity.User;
//import com.example.demo.repository.KuppiRepository;
//import com.example.demo.repository.ReviewRepository;
//import com.example.demo.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class ReviewService {
//    @Autowired
//    private ReviewRepository reviewRepository;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private KuppiRepository kuppiRepository;
//
//    @Autowired
//    private EnrollmentService enrollmentService;
//
//    public List<Review> getReviewsByKuppi(Long kuppiId) {
//        Kuppi kuppi = kuppiRepository.findById(kuppiId)
//                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
//        return reviewRepository.findByKuppi(kuppi);
//    }
//
//    // Add this method to get review by ID
//    public Review getReviewById(Long id) {
//        return reviewRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
//    }
//
//    public List<Review> getReviewsByStudent(Long studentId) {
//        User student = userRepository.findById(studentId)
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//        return reviewRepository.findByStudent(student);
//    }
//
//    public Review createReview(ReviewDto reviewDto, Long studentId) {
//        User student = userRepository.findById(studentId)
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//        Kuppi kuppi = kuppiRepository.findById(reviewDto.getKuppiId())
//                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
//
//        // Check if student is enrolled in the kuppi
//        if (!enrollmentService.isStudentEnrolled(studentId, reviewDto.getKuppiId())) {
//            throw new RuntimeException("Student must be enrolled in the Kuppi to leave a review");
//        }
//
//        // Check if student has already reviewed this kuppi
//        if (reviewRepository.existsByStudentAndKuppi(student, kuppi)) {
//            throw new RuntimeException("Student has already reviewed this Kuppi");
//        }
//
//        Review review = new Review();
//        review.setStudent(student);
//        review.setKuppi(kuppi);
//        review.setRating(reviewDto.getRating());
//        review.setComment(reviewDto.getComment());
//
//        return reviewRepository.save(review);
//    }
//
//    public Review updateReview(Long id, ReviewDto reviewDto) {
//        Review review = reviewRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Review not found"));
//        review.setRating(reviewDto.getRating());
//        review.setComment(reviewDto.getComment());
//        return reviewRepository.save(review);
//    }
//
//    public void deleteReview(Long id) {
//        Review review = reviewRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Review not found"));
//        reviewRepository.delete(review);
//    }
//
//    // Add method to get user's rating for a specific kuppi
//    public Review getUserReviewForKuppi(Long kuppiId, Long studentId) {
//        User student = userRepository.findById(studentId)
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//        Kuppi kuppi = kuppiRepository.findById(kuppiId)
//                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
//
//        return reviewRepository.findByStudentAndKuppi(student, kuppi)
//                .orElse(null);
//    }
//}

// src/main/java/com/example/demo/service/ReviewService.java (updated)
package com.example.demo.service;

import com.example.demo.dto.ReviewDto;
import com.example.demo.entity.Kuppi;
import com.example.demo.entity.Review;
import com.example.demo.entity.User;
import com.example.demo.repository.KuppiRepository;
import com.example.demo.repository.ReviewRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KuppiRepository kuppiRepository;

    @Autowired
    private EnrollmentService enrollmentService;

    public List<Review> getReviewsByKuppi(Long kuppiId) {
        Kuppi kuppi = kuppiRepository.findById(kuppiId)
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
        return reviewRepository.findByKuppi(kuppi);
    }

    // Add this method to get review by ID
    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
    }


    public List<Review> getReviewsByStudent(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return reviewRepository.findByStudent(student);
    }

    public Review createReview(ReviewDto reviewDto, Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Kuppi kuppi = kuppiRepository.findById(reviewDto.getKuppiId())
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));

        // Check if student is enrolled in the kuppi
        if (!enrollmentService.isStudentEnrolled(studentId, reviewDto.getKuppiId())) {
            throw new RuntimeException("Student must be enrolled in the Kuppi to leave a review");
        }

        // Check if student has already reviewed this kuppi
        if (reviewRepository.existsByStudentAndKuppi(student, kuppi)) {
            throw new RuntimeException("Student has already reviewed this Kuppi");
        }

        Review review = new Review();
        review.setStudent(student);
        review.setKuppi(kuppi);
        review.setRating(reviewDto.getRating());
        review.setComment(reviewDto.getComment());

        return reviewRepository.save(review);
    }

    public Review updateReview(Long id, ReviewDto reviewDto) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        review.setRating(reviewDto.getRating());
        review.setComment(reviewDto.getComment());
        return reviewRepository.save(review);
    }

    public void deleteReview(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        reviewRepository.delete(review);
    }

    // Add method to get user's rating for a specific kuppi
    public Review getUserReviewForKuppi(Long kuppiId, Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Kuppi kuppi = kuppiRepository.findById(kuppiId)
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));

        return reviewRepository.findByStudentAndKuppi(student, kuppi)
                .orElse(null);
    }
}