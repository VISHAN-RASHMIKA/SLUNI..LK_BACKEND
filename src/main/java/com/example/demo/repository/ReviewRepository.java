package com.example.demo.repository;

import com.example.demo.entity.User;

import com.example.demo.entity.Kuppi;
import com.example.demo.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
//
//@Repository
//public interface ReviewRepository extends JpaRepository<Review, Long> {
//    List<Review> findByKuppi(Kuppi kuppi);
//
//    List<Review> findByStudent(User student);
//
//    boolean existsByStudentAndKuppi(User student, Kuppi kuppi);
//}

import java.util.Optional;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByKuppi(Kuppi kuppi);

    List<Review> findByStudent(User student);

    boolean existsByStudentAndKuppi(User student, Kuppi kuppi);

    Optional<Review> findByStudentAndKuppi(User student, Kuppi kuppi);
}
