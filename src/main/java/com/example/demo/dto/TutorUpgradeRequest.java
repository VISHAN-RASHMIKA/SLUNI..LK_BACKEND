////package com.example.demo.dto;
////
////import lombok.Data;
////
////@Data
////public class TutorUpgradeRequest {
////    private String qualifications;
////    private String expertiseSubjects;  // can be comma separated or JSON later
////}
//
//// src/main/java/com/example/demo/dto/TutorUpgradeRequest.java
//package com.example.demo.dto;
//
//import jakarta.validation.constraints.NotBlank;
//import lombok.Data;
//
//@Data
//public class TutorUpgradeRequest {
//    @NotBlank(message = "Qualifications are required")
//    private String qualifications;
//
//    @NotBlank(message = "Expertise subjects are required")
//    private String expertiseSubjects;
//}


package com.example.demo.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Data
public class TutorUpgradeRequest {
    private String qualifications;
    private String expertiseSubjects;
    private List<MultipartFile> certificates; // Just list of files, no types needed
}