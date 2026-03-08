//package com.example.demo.dto;
//
//public class ReviewResponseDto {
//}

package com.example.demo.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ReviewResponseDto {
    private Long id;
    private Integer rating;
    private String comment;
    private String studentName;
    private LocalDateTime createdAt;
}