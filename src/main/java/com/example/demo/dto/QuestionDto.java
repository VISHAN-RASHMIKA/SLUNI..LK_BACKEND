package com.example.demo.dto;

import lombok.Data;

@Data
public class QuestionDto {
    private Long id;
    private Long kuppiId;
    private String question;
    private String answer; // Add this field

}
