package com.example.demo.repository;

import com.example.demo.entity.Kuppi;
import com.example.demo.entity.Question;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByKuppi(Kuppi kuppi);

    List<Question> findByStudent(User student);

    List<Question> findByKuppiAndAnswerIsNull(Kuppi kuppi);

    // Add this method to get questions by both kuppi and student
    List<Question> findByKuppiAndStudent(Kuppi kuppi, User student);
}
