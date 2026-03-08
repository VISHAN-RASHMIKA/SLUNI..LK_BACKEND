//package com.example.demo.service;
//
//import com.example.demo.dto.UniversityDto;
//import com.example.demo.entity.University;
//import com.example.demo.repository.UniversityRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class UniversityService {
//    @Autowired
//    private UniversityRepository universityRepository;
//
//    public University createUniversity(UniversityDto universityDto) {
//        University university = new University();
//        university.setName(universityDto.getName());
//        university.setDescription(universityDto.getDescription());
//        university.setLocation(universityDto.getLocation());
//
//        return universityRepository.save(university);
//    }
//
//    public List<University> getAllUniversities() {
//        return universityRepository.findAll();
//    }
//
//    public University getUniversityById(Long id) {
//        return universityRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("University not found with id: " + id));
//    }
//
//    public University updateUniversity(Long id, UniversityDto universityDto) {
//        University university = getUniversityById(id);
//        university.setName(universityDto.getName());
//        university.setDescription(universityDto.getDescription());
//        university.setLocation(universityDto.getLocation());
//
//        return universityRepository.save(university);
//    }
//
//    public void deleteUniversity(Long id) {
//        University university = getUniversityById(id);
//        universityRepository.delete(university);
//    }
//}


// src/main/java/com/example/demo/service/UniversityService.java
package com.example.demo.service;

import com.example.demo.dto.UniversityDto;
import com.example.demo.entity.University;
import com.example.demo.repository.UniversityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class UniversityService {
    @Autowired
    private UniversityRepository universityRepository;

    @Autowired
    private CloudinaryService cloudinaryService;

    public University createUniversity(UniversityDto universityDto, MultipartFile imageFile) throws IOException {
        University university = new University();
        university.setName(universityDto.getName());
        university.setDescription(universityDto.getDescription());
        university.setLocation(universityDto.getLocation());

        // Upload image if provided
        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(imageFile, "universities");
            university.setImageUrl(imageUrl);
        }

        return universityRepository.save(university);
    }

    public List<University> getAllUniversities() {
        return universityRepository.findAll();
    }

    public University getUniversityById(Long id) {
        return universityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("University not found with id: " + id));
    }

    public University updateUniversity(Long id, UniversityDto universityDto, MultipartFile imageFile) throws IOException {
        University university = getUniversityById(id);
        university.setName(universityDto.getName());
        university.setDescription(universityDto.getDescription());
        university.setLocation(universityDto.getLocation());

        // Upload new image if provided
        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(imageFile, "universities");
            university.setImageUrl(imageUrl);
        }

        return universityRepository.save(university);
    }

    public void deleteUniversity(Long id) {
        University university = getUniversityById(id);
        universityRepository.delete(university);
    }
}