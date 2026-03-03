package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UniversityDto {
    @NotBlank
    private String name;

    private String description;

    private String location;

    // src/main/java/com/example/demo/dto/UniversityDto.java
// Add this field to your existing UniversityDto
    private String imageUrl;

    // Add getter and setter if you're not using Lombok
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
