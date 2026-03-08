//package com.example.demo.service;
//
//
//import com.example.demo.dto.RecommendationResponse;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.List;
//
//@Service
//public class RecommendationService {
//
//    @Value("${recommendation.api.url:http://localhost:8000}")
//    private String recommendationApiUrl;
//
//    private final RestTemplate restTemplate;
//
//    public RecommendationService() {
//        this.restTemplate = new RestTemplate();
//    }
//
//    public RecommendationResponse getRecommendations(Long studentId, int topN) {
//        try {
//            String url = recommendationApiUrl + "/recommendations/" + studentId + "?top_n=" + topN;
//            return restTemplate.getForObject(url, RecommendationResponse.class);
//        } catch (Exception e) {
//            // Log the error and return an empty response
//            System.err.println("Error getting recommendations: " + e.getMessage());
//            return new RecommendationResponse(studentId, List.of());
//        }
//    }
//
//    public void refreshRecommendations() {
//        try {
//            String url = recommendationApiUrl + "/refresh";
//            restTemplate.postForObject(url, null, String.class);
//        } catch (Exception e) {
//            System.err.println("Error refreshing recommendations: " + e.getMessage());
//        }
//    }
//}

package com.example.demo.service;

import com.example.demo.dto.RecommendationResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.List;

@Service
public class RecommendationService {

    @Value("${recommendation.api.url:http://localhost:8000}")
    private String recommendationApiUrl;

    private final RestTemplate restTemplate;

    public RecommendationService() {
        this.restTemplate = new RestTemplate();
    }

    public RecommendationResponse getRecommendations(Long studentId, int topN) {
        try {
            String url = recommendationApiUrl + "/recommendations/" + studentId + "?top_n=" + topN;
            RecommendationResponse response = restTemplate.getForObject(url, RecommendationResponse.class);

            // Log for debugging (optional)
            if (response != null && response.getRecommendations() != null) {
                System.out.println("Received " + response.getRecommendations().size() + " recommendations");
                response.getRecommendations().forEach(rec ->
                        System.out.println("Recommendation " + rec.getId() + " imageUrl: " + rec.getImageUrl())
                );
            }

            return response;
        } catch (RestClientException e) {
            System.err.println("Error getting recommendations: " + e.getMessage());
            return new RecommendationResponse(studentId, List.of());
        }
    }

    public void refreshRecommendations() {
        try {
            String url = recommendationApiUrl + "/refresh";
            restTemplate.postForObject(url, null, String.class);
        } catch (RestClientException e) {
            System.err.println("Error refreshing recommendations: " + e.getMessage());
        }
    }
}