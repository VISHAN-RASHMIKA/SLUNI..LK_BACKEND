package com.example.demo.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class StudentProfileDto {
    private Long id;
    private String fullName;
    private String email;
    private String university;
    private String department;
    private String degree;
    private Integer academicYear;
    private LocalDateTime joinedDate;
    private Integer totalPurchasedKuppis;
    private Integer totalQuestionsAsked;
    private Integer totalReviewsGiven;
}