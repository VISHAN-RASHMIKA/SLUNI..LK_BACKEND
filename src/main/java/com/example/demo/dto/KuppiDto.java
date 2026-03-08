//package com.example.demo.dto;
//
//
//import lombok.Data;
//
//import java.util.List;
//
//@Data
//public class KuppiDto {
//    private Long id;
//    private String title;
//    private String description;
//    private Long tutorId;
//    private Long universityId;
//    private Long departmentId;
//    private Long degreeId;
//    private Long subjectId;
//    private Integer academicYear;
//    private Double price;
//    private String status;
//    private List<KuppiContentDto> contents;
//
//
//}


package com.example.demo.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class KuppiDto {
    private Long id;
    private String title;
    private String description;
    private Long tutorId;
    private Long universityId;
    private Long departmentId;
    private Long degreeId;
    private Long subjectId;
    private Integer academicYear;

    private BigDecimal price;          // ← changed to BigDecimal

    private String status;
    private List<KuppiContentDto> contents;


    // src/main/java/com/example/demo/dto/KuppiDto.java
// Add this field to your existing KuppiDto
    private String imageUrl;

    // Add getter and setter if you're not using Lombok
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}