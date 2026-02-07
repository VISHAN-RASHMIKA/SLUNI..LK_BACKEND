package com.example.demo.repository;

import com.example.demo.entity.Enrollment;
import com.example.demo.entity.User;

import com.example.demo.entity.Kuppi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudent(User student);

    List<Enrollment> findByKuppi(Kuppi kuppi);

    boolean existsByStudentAndKuppiAndExpiryDateAfter(User student, Kuppi kuppi, LocalDateTime date);
}