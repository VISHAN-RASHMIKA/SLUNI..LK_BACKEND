//package com.example.demo.repository;
//
//import com.example.demo.entity.Role;
//import com.example.demo.entity.Tutor;
//import com.example.demo.entity.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//import java.util.Optional;
//
////public interface UserRepository extends JpaRepository<User, Long> {
////    Optional<User> findByEmail(String email);
////}
//
////
////public interface UserRepository extends JpaRepository<User, Long> {
////    Optional<User> findByEmail(String email);
////
////    List<Tutor> findByRoleAndIsVerified(Role role, boolean isVerified);
////}
//
//// src/main/java/com/example/demo/repository/UserRepository.java
//
//import com.example.demo.entity.Role;
//import com.example.demo.entity.User;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public interface UserRepository extends JpaRepository<User, Long> {
//    Optional<User> findByEmail(String email);
//    List<User> findByRoleAndIsVerified(Role role, boolean isVerified);
//}

// src/main/java/com/example/demo/repository/UserRepository.java
package com.example.demo.repository;

import com.example.demo.entity.Role;
import com.example.demo.entity.Tutor;
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // This method correctly finds all instances of the Tutor subclass
    List<Tutor> findByRole(Role role);
}