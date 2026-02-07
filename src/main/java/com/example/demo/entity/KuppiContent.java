package com.example.demo.entity;

// KuppiContent.java

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

//@Entity
//@Table(name = "kuppi_contents")
//@Data
//public class KuppiContent {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "kuppi_id", nullable = false)
//    private Kuppi kuppi;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private ContentType type;
//
//    @Column(nullable = false)
//    private String title;
//
//    @Column(columnDefinition = "TEXT")
//    private String url; // For YouTube links
//
//    @Column(columnDefinition = "BLOB")
//    private byte[] fileData; // For PDFs and slides
//
//    @Column(name = "file_name")
//    private String fileName;
//
//    @Column(name = "file_size")
//    private Long fileSize;
//
//    @Column(name = "content_type")
//    private String contentType;
//
//    @CreationTimestamp
//    @Column(name = "created_at", updatable = false)
//    private LocalDateTime createdAt;
//
//    public enum ContentType {
//        VIDEO, PDF, SLIDE
//    }
////}
//
//// src/main/java/com/example/demo/entity/KuppiContent.java
//@Entity
//@Data
//@Table(name = "kuppi_contents")
//public class KuppiContent {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "kuppi_id")
//    private Kuppi kuppi;
//
//    @Enumerated(EnumType.STRING)
//    private ContentType type;
//
//    private String title;
//
//    @Column(columnDefinition = "TEXT")
//    private String textDescription;
//
//    private String url;
//
//    // Remove file-related fields since we're not using them anymore
//
//    // Getters and setters
//    // ...
//
//    public enum ContentType {
//        VIDEO, DOCUMENT, QUIZ, LINK
//    }
//}

// src/main/java/com/example/demo/entity/KuppiContent.java

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "kuppi_contents")
@Data
public class KuppiContent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "kuppi_id")
    @JsonBackReference   // ← Prevents going back to Kuppi → breaks recursion
    private Kuppi kuppi;

    @Enumerated(EnumType.STRING)
    private ContentType type;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String textDescription;

    private String url;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum ContentType {
        VIDEO, DOCUMENT
    }
}