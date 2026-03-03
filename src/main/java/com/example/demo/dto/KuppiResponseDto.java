//////////package com.example.demo.dto;
//////////
//////////
//////////import lombok.Data;
//////////
//////////import java.util.List;
//////////
////////////@Data
////////////public class KuppiResponseDto {
////////////    private Long id;
////////////    private String title;
////////////    private String description;
////////////    private Double price;
////////////    private Integer academicYear;
////////////    private String status;
////////////    private List<KuppiContentDto> contents;
////////////}
//////////
//////////
//////////import lombok.Data;
//////////import java.util.List;
//////////
////////////@Data
////////////public class KuppiResponseDto {
////////////
////////////    private Long id;
////////////    private String title;
////////////    private String description;
////////////    private Double price;
////////////    private Integer academicYear;
////////////    private String status;
////////////
////////////    // ✅ Tutor info for frontend
////////////    private Long tutorId;
////////////    private String tutorFullName;
////////////
////////////    private List<KuppiContentDto> contents;
////////////}
//////////
//////////
//////////
//////////import lombok.Data;
//////////import java.math.BigDecimal;
//////////import java.util.List;
//////////
//////////@Data
//////////public class KuppiResponseDto {
//////////    private Long id;
//////////    private String title;
//////////    private String description;
//////////
//////////    private BigDecimal price;          // ← changed to BigDecimal
//////////
//////////    private Integer academicYear;
//////////    private String status;
//////////
//////////    private Long tutorId;
//////////    private String tutorFullName;
//////////
//////////    private List<KuppiContentDto> contents;
//////////}
////////
////////// src/main/java/com/example/demo/dto/KuppiResponseDto.java
////////package com.example.demo.dto;
////////
////////import lombok.Data;
////////import java.math.BigDecimal;
////////import java.util.List;
////////
////////@Data
////////public class KuppiResponseDto {
////////    private Long id;
////////    private String title;
////////    private String description;
////////    private BigDecimal price;
////////    private Integer academicYear;
////////    private String status;
////////    private Long tutorId;
////////    private String tutorFullName;
////////    private List<KuppiContentDto> contents;
////////
////////    // Add rating fields
////////    private Double averageRating;
////////    private Integer ratingCount;
////////}
//////package com.example.demo.dto;
//////
//////import lombok.Data;
//////import java.math.BigDecimal;
//////import java.util.List;
//////
//////@Data
//////public class KuppiResponseDto {
//////    private Long id;
//////    private String title;
//////    private String description;
//////    private BigDecimal price;
//////    private Integer academicYear;
//////    private String status;
//////    private Long tutorId;
//////    private String tutorFullName;
//////    private String imageUrl;  // Add this field
//////    private List<KuppiContentDto> contents;
//////    private Double averageRating;
//////    private Integer ratingCount;
//////}
////package com.example.demo.dto;
////
////import lombok.Data;
////import java.math.BigDecimal;
////import java.util.List;
////
////@Data
////public class KuppiResponseDto {
////    private Long id;
////    private String title;
////    private String description;
////    private BigDecimal price;
////    private Integer academicYear;
////    private String status;
////    private Long tutorId;
////    private String tutorFullName;
////    private String imageUrl;
////    private List<KuppiContentDto> contents;
////
////    // Rating fields
////    private Double averageRating;
////    private Integer ratingCount;
////    private String ratingStars;
////    private Integer fiveStarCount;
////    private Integer fourStarCount;
////    private Integer threeStarCount;
////    private Integer twoStarCount;
////    private Integer oneStarCount;
////    private List<ReviewDto> recentReviews;
////}
//package com.example.demo.dto;
//
//import lombok.Data;
//import java.math.BigDecimal;
//import java.util.List;
//
//@Data
//public class KuppiResponseDto {
//    private Long id;
//    private String title;
//    private String description;
//    private BigDecimal price;
//    private Integer academicYear;
//    private String status;
//    private Long tutorId;
//    private String tutorFullName;
//    private String imageUrl;
//    private List<KuppiContentDto> contents;
//
//    // Rating fields
//    private Double averageRating;
//    private Integer ratingCount;
//    private String ratingStars;
//    private Integer fiveStarCount;
//    private Integer fourStarCount;
//    private Integer threeStarCount;
//    private Integer twoStarCount;
//    private Integer oneStarCount;
//    private List<ReviewResponseDto> recentReviews;  // Changed to ReviewResponseDto
//}


package com.example.demo.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class KuppiResponseDto {
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private Integer academicYear;
    private String status;
    private Long tutorId;
    private String tutorFullName;
    private String imageUrl;
    private List<KuppiContentDto> contents;

    // Add enrollments field
    private Integer enrollments;

    // Rating fields
    private Double averageRating;
    private Integer ratingCount;
    private String ratingStars;
    private Integer fiveStarCount;
    private Integer fourStarCount;
    private Integer threeStarCount;
    private Integer twoStarCount;
    private Integer oneStarCount;
    private List<ReviewResponseDto> recentReviews;
}