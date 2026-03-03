////package com.example.demo.service;
////
////import com.example.demo.entity.Role;
////import com.example.demo.entity.Tutor;
////import com.example.demo.repository.UserRepository;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.stereotype.Service;
////
////import java.util.List;
////
////@Service
////public class TutorService {
////    @Autowired
////    private UserRepository userRepository;
////
////    public List<Tutor> getPendingTutors() {
////        return userRepository.findByRoleAndIsVerified(Role.TUTOR, false);
////    }
////
////    public void verifyTutor(Long id) {
////        Tutor tutor = (Tutor) userRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + id));
////
////        if (tutor.getRole() != Role.TUTOR) {
////            throw new RuntimeException("User is not a tutor");
////        }
////
////        tutor.setVerified(true);
////        userRepository.save(tutor);
////    }
////
////    public void rejectTutor(Long id) {
////        Tutor tutor = (Tutor) userRepository.findById(id)
////                .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + id));
////
////        if (tutor.getRole() != Role.TUTOR) {
////            throw new RuntimeException("User is not a tutor");
////        }
////
////        userRepository.delete(tutor);
////    }
////}
//
//
//// src/main/java/com/example/demo/service/TutorService.java
//package com.example.demo.service;
//
//import com.example.demo.entity.Role;
//import com.example.demo.entity.User;
//import com.example.demo.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class TutorService {
//    @Autowired
//    private UserRepository userRepository;
//
//    public List<User> getPendingTutors() {
//        return userRepository.findByRoleAndIsVerified(Role.TUTOR, false);
//    }
//
//    public void verifyTutor(Long id) {
//        User user = userRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + id));
//
//        if (user.getRole() != Role.TUTOR) {
//            throw new RuntimeException("User is not a tutor");
//        }
//
//        user.setVerified(true);
//        userRepository.save(user);
//    }
//
//    public void rejectTutor(Long id) {
//        User user = userRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + id));
//
//        if (user.getRole() != Role.TUTOR) {
//            throw new RuntimeException("User is not a tutor");
//        }
//
//        // Instead of deleting, just keep the user as a student
//        user.setRole(Role.STUDENT);
//        user.setQualifications(null);
//        user.setExpertiseSubjects(null);
//        user.setVerified(false);
//        user.setWalletBalance(0.0);
//
//        userRepository.save(user);
//    }
//}

// src/main/java/com/example/demo/service/TutorService.java
package com.example.demo.service;

import com.example.demo.entity.Role;
import com.example.demo.entity.Tutor;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TutorService {
    @Autowired
    private UserRepository userRepository;

    // This now correctly returns a List of Tutor objects
    public List<Tutor> getPendingTutors() {
        return userRepository.findByRole(Role.TUTOR).stream()
                .filter(tutor -> !tutor.isVerified())
                .toList();
    }

    @Transactional
    public void verifyTutor(Long id) {
        Tutor tutor = (Tutor) userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + id));

        if (tutor.getRole() != Role.TUTOR) {
            throw new RuntimeException("User is not a tutor");
        }

        tutor.setVerified(true);
        userRepository.save(tutor);
    }

    @Transactional
    public void rejectTutor(Long id) {
        Tutor tutor = (Tutor) userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tutor not found with id: " + id));

        if (tutor.getRole() != Role.TUTOR) {
            throw new RuntimeException("User is not a tutor");
        }

        // When rejecting, we delete the Tutor application.
        // This is safe because we are no longer converting the user back to a student.
        userRepository.delete(tutor);
    }
}