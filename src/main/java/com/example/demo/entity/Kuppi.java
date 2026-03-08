//package com.example.demo.entity;
//
//// Kuppi.java
//
////import com.fasterxml.jackson.annotation.JsonIdentityInfo;
////import com.fasterxml.jackson.annotation.JsonManagedReference;
////import com.fasterxml.jackson.annotation.ObjectIdGenerators;
////import jakarta.persistence.*;
////import lombok.Data;
////import lombok.EqualsAndHashCode;
////import org.hibernate.annotations.CreationTimestamp;
////import org.hibernate.annotations.UpdateTimestamp;
////
////import java.math.BigDecimal;
////import java.time.LocalDateTime;
////import java.util.List;
////
////@Entity
////@Table(name = "kuppis")
////@Data
////@EqualsAndHashCode(callSuper = false)
////@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
////public class Kuppi {
////    @Id
////    @GeneratedValue(strategy = GenerationType.IDENTITY)
////    private Long id;
////
////    @Column(nullable = false)
////    private String title;
////
////    @Column(columnDefinition = "TEXT")
////    private String description;
////
////    @ManyToOne
////    @JoinColumn(name = "tutor_id", nullable = false)
////    private User tutor;
////
////    @ManyToOne
////    @JoinColumn(name = "university_id", nullable = false)
////    private University university;
////
////    @ManyToOne
////    @JoinColumn(name = "department_id", nullable = false)
////    private Department department;
////
////    @ManyToOne
////    @JoinColumn(name = "degree_id", nullable = false)
////    private Degree degree;
////
////    @ManyToOne
////    @JoinColumn(name = "subject_id", nullable = false)
////    private Subject subject;
////
////    @Column(name = "academic_year", nullable = false)
////    private Integer academicYear;
////
//////    @Column(nullable = false)
//////    private Double price;
////
////    @Column(nullable = false, precision = 10, scale = 2)
////    private BigDecimal price;
////
////    @Enumerated(EnumType.STRING)
////    @Column(nullable = false)
////    private KuppiStatus status = KuppiStatus.PENDING;
////
////    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
////    @JsonManagedReference   // ← VERY IMPORTANT: only serialize from parent side
////    private List<KuppiContent> contents;
////
////    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
////    private List<Enrollment> enrollments;
////
////    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
////    private List<Review> reviews;
////
////    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
////    private List<Question> questions;
////
////    @CreationTimestamp
////    @Column(name = "created_at", updatable = false)
////    private LocalDateTime createdAt;
////
////    @UpdateTimestamp
////    @Column(name = "updated_at")
////    private LocalDateTime updatedAt;
////
////    public enum KuppiStatus {
////        PENDING, APPROVED, REJECTED
////    }
////
////
////    // src/main/java/com/example/demo/entity/Kuppi.java
////// Add this field to your existing Kuppi entity
////    @Column(name = "image_url")
////    private String imageUrl;
////
////    // Add getter and setter if you're not using Lombok
////    public String getImageUrl() {
////        return imageUrl;
////    }
////
////    public void setImageUrl(String imageUrl) {
////        this.imageUrl = imageUrl;
////    }
////}
//
//import jakarta.persistence.*;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Entity
//@Table(name = "kuppis")
//@Data
//@EqualsAndHashCode(callSuper = false)
//// Remove this annotation:
//// @JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
//public class Kuppi {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false)
//    private String title;
//
//    @Column(columnDefinition = "TEXT")
//    private String description;
//
//    @ManyToOne
//    @JoinColumn(name = "tutor_id", nullable = false)
//    private User tutor;
//
//    @ManyToOne
//    @JoinColumn(name = "university_id", nullable = false)
//    private University university;
//
//    @ManyToOne
//    @JoinColumn(name = "department_id", nullable = false)
//    private Department department;
//
//    @ManyToOne
//    @JoinColumn(name = "degree_id", nullable = false)
//    private Degree degree;
//
//    @ManyToOne
//    @JoinColumn(name = "subject_id", nullable = false)
//    private Subject subject;
//
//    @Column(name = "academic_year", nullable = false)
//    private Integer academicYear;
//
//    @Column(nullable = false, precision = 10, scale = 2)
//    private BigDecimal price;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private KuppiStatus status = KuppiStatus.PENDING;
//
//    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    // Remove this annotation:
//    // @JsonManagedReference
//    private List<KuppiContent> contents;
//
//    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<Enrollment> enrollments;
//
//    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<Review> reviews;
//
//    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<Question> questions;
//
//    @CreationTimestamp
//    @Column(name = "created_at", updatable = false)
//    private LocalDateTime createdAt;
//
//    @UpdateTimestamp
//    @Column(name = "updated_at")
//    private LocalDateTime updatedAt;
//
//    public enum KuppiStatus {
//        PENDING, APPROVED, REJECTED
//    }
//
//    @Column(name = "image_url")
//    private String imageUrl;
//}
package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "kuppis")
@Data
@EqualsAndHashCode(callSuper = false)
public class Kuppi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne
    @JoinColumn(name = "tutor_id", nullable = false)
    private User tutor;

    @ManyToOne
    @JoinColumn(name = "university_id", nullable = false)
    private University university;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @ManyToOne
    @JoinColumn(name = "degree_id", nullable = false)
    private Degree degree;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Column(name = "academic_year", nullable = false)
    private Integer academicYear;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private KuppiStatus status = KuppiStatus.PENDING;

    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference  // This is the parent side of the relationship
    private List<KuppiContent> contents;

    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Enrollment> enrollments;

    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews;

//    @OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<Question> questions;
// In Kuppi.java, add @JsonIgnore to the questions list
@OneToMany(mappedBy = "kuppi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
@JsonIgnore  // Add this to break the circular reference
private List<Question> questions;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "image_url")
    private String imageUrl;

    public enum KuppiStatus {
        PENDING, APPROVED, REJECTED
    }
}