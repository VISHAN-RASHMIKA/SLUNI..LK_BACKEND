////package com.example.demo.entity;
////
////import jakarta.persistence.*;
////import lombok.AllArgsConstructor;
////import lombok.Data;
////import lombok.EqualsAndHashCode;
////import lombok.NoArgsConstructor;
////import org.hibernate.annotations.CreationTimestamp;
////import org.hibernate.annotations.UpdateTimestamp;
////
////import java.time.LocalDateTime;
////
//////@Entity
//////@Table(name = "users")
//////@Inheritance(strategy = InheritanceType.JOINED)
//////@Data
//////@NoArgsConstructor
//////@AllArgsConstructor
//////public abstract class User {
//////
//////    @Id
//////    @GeneratedValue(strategy = GenerationType.IDENTITY)
//////    private Long id;
//////
//////    @Column(unique = true, nullable = false)
//////    private String email;
//////
//////    @Column(nullable = false)
//////    private String password; // Will be hashed
//////
//////    @Column(nullable = false)
//////    private String fullName;
//////
//////    @Enumerated(EnumType.STRING)
//////    @Column(nullable = false)
//////    private Role role;
//////
//////    private boolean isActive = true;
//////}
////
////
////
//////@Entity
//////@Table(name = "users")
//////@Inheritance(strategy = InheritanceType.JOINED)
//////@Data
//////@NoArgsConstructor
//////@AllArgsConstructor
//////@EqualsAndHashCode(callSuper = false)  // Base class doesn't extend anything else
//////public abstract class User {
//////
//////    @Id
//////    @GeneratedValue(strategy = GenerationType.IDENTITY)
//////    private Long id;
//////
//////    @Column(unique = true, nullable = false)
//////    private String email;
//////
//////    @Column(nullable = false)
//////    private String password;
//////
//////    @Column(nullable = false)
//////    private String fullName;
//////
//////    @Enumerated(EnumType.STRING)
//////    @Column(nullable = false)
//////    private Role role;
//////
//////    private boolean isActive = true;
//////}
////
////@Entity
////@Table(name = "users")
////@Inheritance(strategy = InheritanceType.JOINED)
////@Data
////@NoArgsConstructor
////@AllArgsConstructor
////@EqualsAndHashCode(callSuper = false)
////public abstract class User {
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    private Long id;
////
////    @Column(unique = true, nullable = false)
////    private String email;
////
////    @Column(nullable = false)
////    private String password;
////
////    @Column(nullable = false)
////    private String fullName;
////
////    @Enumerated(EnumType.STRING)
////    @Column(nullable = false)
////    private Role role;
////
////    private boolean isActive = true;
////
////    @CreationTimestamp
////    @Column(name = "created_at", updatable = false)
////    private LocalDateTime createdAt;
////
////    @UpdateTimestamp
////    @Column(name = "updated_at")
////    private LocalDateTime updatedAt;
////}
//
//// src/main/java/com/example/demo/entity/User.java
//package com.example.demo.entity;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import lombok.EqualsAndHashCode;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "users")
//@Inheritance(strategy = InheritanceType.JOINED)
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@EqualsAndHashCode(callSuper = false)
//public abstract class User {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(unique = true, nullable = false)
//    private String email;
//
//    @Column(nullable = false)
//    private String password;
//
//    @Column(nullable = false)
//    private String fullName;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private Role role;
//
//    private boolean isActive = true;
//
//    // Tutor-specific fields (can be null for students)
//    @Column(columnDefinition = "TEXT")
//    private String qualifications;
//
//    private String expertiseSubjects;
//
//    private boolean isVerified = false;
//
//    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
//    private Double walletBalance = 0.0;
//
//    @CreationTimestamp
//    @Column(name = "created_at", updatable = false)
//    private LocalDateTime createdAt;
//
//    @UpdateTimestamp
//    @Column(name = "updated_at")
//    private LocalDateTime updatedAt;
//}

// src/main/java/com/example/demo/entity/User.java
package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public abstract class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}