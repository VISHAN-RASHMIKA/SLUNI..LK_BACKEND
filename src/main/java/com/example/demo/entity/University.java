package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.Data;

//@Entity
//@Table(name = "universities")
//@Data
//public class University {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String name; // e.g., "University of Colombo"
//}


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "universities")
@Data
public class University {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // e.g., "University of Colombo"

    private String description;

    private String location;

    // src/main/java/com/example/demo/entity/University.java
// Add this field to your existing University entity
    @Column(name = "image_url")
    private String imageUrl;

    // Add getter and setter if you're not using Lombok
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

}