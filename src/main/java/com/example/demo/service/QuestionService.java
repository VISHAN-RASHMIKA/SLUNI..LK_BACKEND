package com.example.demo.service;

import com.example.demo.dto.QuestionDto;
import com.example.demo.entity.Kuppi;
import com.example.demo.entity.Question;
import com.example.demo.entity.User;
import com.example.demo.repository.KuppiRepository;
import com.example.demo.repository.QuestionRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KuppiRepository kuppiRepository;

    @Autowired
    private EnrollmentService enrollmentService;

    public List<Question> getQuestionsByKuppi(Long kuppiId) {
        Kuppi kuppi = kuppiRepository.findById(kuppiId)
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
        return questionRepository.findByKuppi(kuppi);
    }

    public List<Question> getUnansweredQuestionsByKuppi(Long kuppiId) {
        Kuppi kuppi = kuppiRepository.findById(kuppiId)
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
        return questionRepository.findByKuppiAndAnswerIsNull(kuppi);
    }

    public List<Question> getQuestionsByStudent(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return questionRepository.findByStudent(student);
    }

    public Question createQuestion(QuestionDto questionDto, Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Kuppi kuppi = kuppiRepository.findById(questionDto.getKuppiId())
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));

        // Check if student is enrolled in the kuppi
        if (!enrollmentService.isStudentEnrolled(studentId, questionDto.getKuppiId())) {
            throw new RuntimeException("Student must be enrolled in the Kuppi to ask a question");
        }

        Question question = new Question();
        question.setStudent(student);
        question.setKuppi(kuppi);
        question.setQuestion(questionDto.getQuestion());

        return questionRepository.save(question);
    }

    public Question getQuestionById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));
    }

    public Question answerQuestion(Long id, QuestionDto questionDto, Long tutorId) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        User tutor = userRepository.findById(tutorId)
                .orElseThrow(() -> new RuntimeException("Tutor not found"));

        // Check if the tutor is the owner of the kuppi
        if (!question.getKuppi().getTutor().getId().equals(tutorId)) {
            throw new RuntimeException("Only the tutor of the Kuppi can answer questions");
        }

        question.setAnswer(questionDto.getAnswer());
        question.setAnsweredBy(tutor);
        question.setAnsweredAt(LocalDateTime.now());

        return questionRepository.save(question);
    }



    public void deleteQuestion(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        questionRepository.delete(question);
    }

    // QuestionService.java
    public List<Question> getQuestionsByKuppiAndStudent(Long kuppiId, Long studentId) {
        Kuppi kuppi = kuppiRepository.findById(kuppiId)
                .orElseThrow(() -> new RuntimeException("Kuppi not found"));
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return questionRepository.findByKuppiAndStudent(kuppi, student);
    }
}

