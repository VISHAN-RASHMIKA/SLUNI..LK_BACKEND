package com.example.demo.controller;

import com.example.demo.dto.QuestionDto;
import com.example.demo.entity.Question;
import com.example.demo.entity.User;

import com.example.demo.service.AuthService;
import com.example.demo.service.QuestionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @Autowired
    private AuthService authService;

    @GetMapping("/kuppi/{kuppiId}")
    public ResponseEntity<List<Question>> getQuestionsByKuppi(@PathVariable Long kuppiId) {
        List<Question> questions = questionService.getQuestionsByKuppi(kuppiId);
        return ResponseEntity.ok(questions);
    }

    @GetMapping("/kuppi/{kuppiId}/unanswered")
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<List<Question>> getUnansweredQuestionsByKuppi(
            @PathVariable Long kuppiId,
            HttpServletRequest request) {

        // Get the current user (tutor)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Check if the tutor is the owner of the kuppi
        List<Question> questions = questionService.getUnansweredQuestionsByKuppi(kuppiId);
        if (!questions.isEmpty() && !questions.get(0).getKuppi().getTutor().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only view questions for your own Kuppis");
        }

        return ResponseEntity.ok(questions);
    }

    @GetMapping("/student")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<Question>> getQuestionsByStudent(HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        List<Question> questions = questionService.getQuestionsByStudent(currentUser.getId());
        return ResponseEntity.ok(questions);
    }

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Question> createQuestion(
            @Valid @RequestBody QuestionDto questionDto,
            HttpServletRequest request) {

        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        Question question = questionService.createQuestion(questionDto, currentUser.getId());
        return ResponseEntity.ok(question);
    }

    @PutMapping("/{id}/answer")
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<Question> answerQuestion(
            @PathVariable Long id,
            @Valid @RequestBody QuestionDto questionDto,
            HttpServletRequest request) {

        // Get the current user (tutor)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        Question question = questionService.answerQuestion(id, questionDto, currentUser.getId());
        return ResponseEntity.ok(question);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id, HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Check if the question belongs to the current user
        Question existingQuestion = questionService.getQuestionById(id);
        if (!existingQuestion.getStudent().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only delete your own questions");
        }

        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }


    // QuestionController.java
    @GetMapping("/kuppi/{kuppiId}/my-questions")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<Question>> getMyQuestionsByKuppi(
            @PathVariable Long kuppiId,
            HttpServletRequest request) {

        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        List<Question> questions = questionService.getQuestionsByKuppiAndStudent(
                kuppiId, currentUser.getId());

        return ResponseEntity.ok(questions);
    }


}
