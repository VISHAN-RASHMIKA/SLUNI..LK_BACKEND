package com.example.demo.dto;

import lombok.Data;

@Data
public class ReviewDto {
    private Long id;
    private Long kuppiId;
    private Integer rating;
    private String comment;
}
