////package com.example.demo.dto;
////
////import lombok.Data;
////
////import java.math.BigDecimal;
////import java.util.List;
//////@Data
//////public class KuppiViewDto {
//////    private Long id;
//////    private String title;
//////    private String description;
//////    private BigDecimal price;
//////    private Integer academicYear;
//////    private String status;
//////    private String tutorFullName;
//////    private String universityName;
//////    private String departmentName;
//////    private String degreeName;
//////    private String subjectName;
//////    private List<KuppiContentDto> contents;
//////    // getters & setters
////
////import lombok.Data;
////import java.math.BigDecimal;
////import java.util.List;
////
////@Data
////public class KuppiViewDto {
////    private Long id;
////    private String title;
////    private String description;
////    private BigDecimal price;
////    private Integer academicYear;
////    private String status;
////
////    private Long tutorId;
////    private String tutorFullName;
////
////    private String universityName;
////    private String departmentName;
////    private String degreeName;
////    private String subjectName;
////
////    private List<KuppiContentDto> contents;
////
////    private Double averageRating;
////    private Integer ratingCount;
////
////    // Getters and setters for new fields
////    public Double getAverageRating() {
////        return averageRating;
////    }
////
////    public void setAverageRating(Double averageRating) {
////        this.averageRating = averageRating;
////    }
////
////    public Integer getRatingCount() {
////        return ratingCount;
////    }
////
////    public void setRatingCount(Integer ratingCount) {
////        this.ratingCount = ratingCount;
////    }
////}
//
//// src/main/java/com/example/demo/dto/KuppiViewDto.java
//package com.example.demo.dto;
//
//import lombok.Data;
//import java.math.BigDecimal;
//import java.util.List;
//
//@Data
//public class KuppiViewDto {
//    private Long id;
//    private String title;
//    private String description;
//    private BigDecimal price;
//    private Integer academicYear;
//    private String status;
//    private String imageUrl;  // Add this field
//
//    private Long tutorId;
//    private String tutorFullName;
//
//    private String universityName;
//    private String departmentName;
//    private String degreeName;
//    private String subjectName;
//
//    private List<KuppiContentDto> contents;
//
//    private Double averageRating;
//    private Integer ratingCount;
//}
package com.example.demo.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class KuppiViewDto {
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private Integer academicYear;
    private String status;
    private String imageUrl;

    private Long tutorId;
    private String tutorFullName;

    private String universityName;
    private String departmentName;
    private String degreeName;

    // Add these fields
    private Long subjectId;
    private String subjectName;

    private List<KuppiContentDto> contents;

    private Double averageRating;
    private Integer ratingCount;
}