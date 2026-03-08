//package com.example.demo.dto;
//
//import lombok.Data;
//import java.util.List;
//
//@Data
//public class RecommendationResponse {
//    private Long studentId;
//    private List<RecommendationDto> recommendations;
//
//    public RecommendationResponse() {}
//
//    public RecommendationResponse(Long studentId, List<RecommendationDto> recommendations) {
//        this.studentId = studentId;
//        this.recommendations = recommendations;
//    }
//}

package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

@Data
public class RecommendationResponse {

    // Map Python's "student_id" to Java's "studentId"
    @JsonProperty("student_id")
    private Long studentId;

    // The key "recommendations" is the same in both, so annotation is optional but good for clarity
    private List<RecommendationDto> recommendations;

    public RecommendationResponse() {}

    public RecommendationResponse(Long studentId, List<RecommendationDto> recommendations) {
        this.studentId = studentId;
        this.recommendations = recommendations;
    }
}