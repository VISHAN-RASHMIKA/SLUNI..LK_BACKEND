////package com.example.demo.dto;
////
////import lombok.Data;
////
////@Data
////public class RecommendationDto {
////    private Long id;
////    private String title;
////    private String description;
////    private Double price;
////    private String universityName;
////    private String departmentName;
////    private String degreeName;
////    private String subjectName;
////    private String tutorName;
////    private Double similarityScore;
////}
//
//package com.example.demo.dto;
//
//import com.fasterxml.jackson.annotation.JsonProperty;
//import lombok.Data;
//
//@Data
//public class RecommendationDto {
//    private Long id;
//    private String title;
//    private String description;
//    private Double price;
//
//    // Map Python's "university_name" to Java's "universityName"
//    @JsonProperty("university_name")
//    private String universityName;
//
//    // Map Python's "department_name" to Java's "departmentName"
//    @JsonProperty("department_name")
//    private String departmentName;
//
//    // Map Python's "degree_name" to Java's "degreeName"
//    @JsonProperty("degree_name")
//    private String degreeName;
//
//    // Map Python's "subject_name" to Java's "subjectName"
//    @JsonProperty("subject_name")
//    private String subjectName;
//
//    // Map Python's "tutor_name" to Java's "tutorName"
//    @JsonProperty("tutor_name")
//    private String tutorName;
//
//    // Map Python's "similarity_score" to Java's "similarityScore"
//    @JsonProperty("similarity_score")
//    private Double similarityScore;
//}

package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class RecommendationDto {
    private Long id;
    private String title;
    private String description;
    private Double price;

    @JsonProperty("university_name")
    private String universityName;

    @JsonProperty("department_name")
    private String departmentName;

    @JsonProperty("degree_name")
    private String degreeName;

    @JsonProperty("subject_name")
    private String subjectName;

    @JsonProperty("tutor_name")
    private String tutorName;

    @JsonProperty("similarity_score")
    private Double similarityScore;

    @JsonProperty("image_url")  // Add this annotation
    private String imageUrl;
}