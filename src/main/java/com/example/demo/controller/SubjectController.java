package com.example.demo.controller;

import com.example.demo.entity.Role;
import com.example.demo.entity.Subject;
import com.example.demo.entity.Tutor;
import com.example.demo.entity.User;
import com.example.demo.service.AuthService;
import com.example.demo.service.SubjectService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @Autowired
    private AuthService authService;

    // src/main/java/com/example/demo/controller/SubjectController.java
//    @GetMapping("/tutor/subjects")
    @GetMapping("/subjects/tutor/subjects")
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<List<Subject>> getSubjectsForTutor(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        if (currentUser.getRole() != Role.TUTOR) {
            throw new RuntimeException("User is not a tutor");
        }

        Tutor tutor = (Tutor) currentUser;
        List<Subject> subjects = subjectService.getSubjectsByDegreeAndYear(
                tutor.getDegree().getId(),
                tutor.getAcademicYear()
        );

        return ResponseEntity.ok(subjects);
    }

    @GetMapping("/degree/{degreeId}/year/{academicYear}")
    public List<Subject> getSubjectsByDegreeAndYear(
            @PathVariable Long degreeId,
            @PathVariable Integer academicYear) {
        return subjectService.getSubjectsByDegreeAndYear(degreeId, academicYear);
    }

}
