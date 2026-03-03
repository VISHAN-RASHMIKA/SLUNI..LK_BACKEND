//package com.example.demo.dto;
//
//import lombok.Data;
//import org.springframework.web.multipart.MultipartFile;
//
////@Data
////public class KuppiContentDto {
////    private Long id;
////    private String type;
////    private String title;
////    private String url;
////    private MultipartFile file;
////}
//@Data
//// src/main/java/com/example/demo/dto/KuppiContentDto.java
//public class KuppiContentDto {
//    private Long id;
//    private String type;
//    private String title;
//    private String textDescription;
//    private String url;
//
//    // Getters and setters
//    // ...
//}

// src/main/java/com/example/demo/dto/KuppiContentDto.java
package com.example.demo.dto;

import lombok.Data;

@Data
public class KuppiContentDto {
    private Long id;
    private String type;
    private String title;
    private String textDescription;
    private String url;
}