//package com.example.demo.controller;
//
//import com.example.demo.dto.KuppiContentDto;
//import com.example.demo.dto.KuppiDto;
//
//import com.example.demo.dto.KuppiViewDto;
//import com.example.demo.entity.*;
//import com.example.demo.repository.KuppiRepository;
//import com.example.demo.service.AuthService;
//import com.example.demo.service.KuppiService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.ByteArrayResource;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.core.io.Resource;
//import org.springframework.web.server.ResponseStatusException;
//
//import java.io.IOException;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/kuppis")
//public class KuppiController {
//    @Autowired
//    private KuppiService kuppiService;
//
//    @Autowired
//    private AuthService authService;
//
//    @Autowired
//    private KuppiRepository kuppiRepository;
//
//    @GetMapping
//    public ResponseEntity<List<Kuppi>> getAllKuppis() {
//        List<Kuppi> kuppis = kuppiService.getApprovedKuppis();
//        return ResponseEntity.ok(kuppis);
//    }
//
////    @GetMapping("/{id}")
////    public ResponseEntity<Kuppi> getKuppiById(@PathVariable Long id) {
////        Kuppi kuppi = kuppiService.getKuppiById(id);
////        return ResponseEntity.ok(kuppi);
////    }
//
//    @GetMapping("/{id}")
//    @PreAuthorize("hasRole('TUTOR')")  // ← Add this line
//    public ResponseEntity<Kuppi> getKuppiById(@PathVariable Long id, HttpServletRequest request) {
//        // Get current user
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        Kuppi kuppi = kuppiService.getKuppiById(id);
//
//        // Extra security: only owner can view their own Kuppi details for editing
//        if (!kuppi.getTutor().getId().equals(currentUser.getId())) {
//            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
//                    "You can only view/edit your own Kuppis");
//        }
//
//        return ResponseEntity.ok(kuppi);
//    }
//
//    @GetMapping("/filter")
//    public ResponseEntity<List<Kuppi>> getKuppisByFilters(
//            @RequestParam Long universityId,
//            @RequestParam Long degreeId,
//            @RequestParam Integer academicYear) {
//        List<Kuppi> kuppis = kuppiService.getKuppisByFilters(universityId, degreeId, academicYear);
//        return ResponseEntity.ok(kuppis);
//    }
//
//    @GetMapping("/subject/{subjectId}")
//    public ResponseEntity<List<Kuppi>> getKuppisBySubject(@PathVariable Long subjectId) {
//        List<Kuppi> kuppis = kuppiService.getKuppisBySubject(subjectId);
//        return ResponseEntity.ok(kuppis);
//    }
//
//    @GetMapping("/tutor/{tutorId}")
//    @PreAuthorize("hasRole('TUTOR') or hasRole('ADMIN')")
//    public ResponseEntity<List<Kuppi>> getKuppisByTutor(@PathVariable Long tutorId) {
//        List<Kuppi> kuppis = kuppiService.getKuppisByTutor(tutorId);
//        return ResponseEntity.ok(kuppis);
//    }
//
////    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
////    @PreAuthorize("hasRole('TUTOR')")
////    public ResponseEntity<Kuppi> createKuppi(
////            @RequestPart("kuppi") @Valid KuppiDto kuppiDto,
////            @RequestPart(value = "contents", required = false) List<KuppiContentDto> contentDtos,
////            @RequestPart(value = "files", required = false) List<MultipartFile> files,
////            HttpServletRequest request) {
////
////        // Get the current user (tutor)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        // Set the tutor ID to the current user
////        kuppiDto.setTutorId(currentUser.getId());
////
////        Kuppi kuppi = kuppiService.createKuppi(kuppiDto, contentDtos, files);
////        return ResponseEntity.ok(kuppi);
////    }
//
////    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
////    @PreAuthorize("hasRole('TUTOR')")
////    public ResponseEntity<Kuppi> updateKuppi(
////            @PathVariable Long id,
////            @RequestPart("kuppi") @Valid KuppiDto kuppiDto,
////            @RequestPart(value = "contents", required = false) List<KuppiContentDto> contentDtos,
////            @RequestPart(value = "files", required = false) List<MultipartFile> files,
////            HttpServletRequest request) {
////
////        // Get the current user (tutor)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        // Check if the tutor is the owner of the kuppi
////        Kuppi existingKuppi = kuppiService.getKuppiById(id);
////        if (!existingKuppi.getTutor().getId().equals(currentUser.getId())) {
////            throw new RuntimeException("You can only update your own Kuppis");
////        }
////
////        // Set the tutor ID to the current user
////        kuppiDto.setTutorId(currentUser.getId());
////
////        Kuppi kuppi = kuppiService.updateKuppi(id, kuppiDto, contentDtos, files);
////        return ResponseEntity.ok(kuppi);
////    }
//
//    @DeleteMapping("/{id}")
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<Void> deleteKuppi(@PathVariable Long id, HttpServletRequest request) {
//        // Get the current user (tutor)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Check if the tutor is the owner of the kuppi
//        Kuppi existingKuppi = kuppiService.getKuppiById(id);
//        if (!existingKuppi.getTutor().getId().equals(currentUser.getId())) {
//            throw new RuntimeException("You can only delete your own Kuppis");
//        }
//
//        kuppiService.deleteKuppi(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @GetMapping("/{id}/contents")
//    public ResponseEntity<List<KuppiContent>> getKuppiContents(@PathVariable Long id) {
//        List<KuppiContent> contents = kuppiService.getKuppiContents(id);
//        return ResponseEntity.ok(contents);
//    }
//
////    @GetMapping("/contents/{contentId}/file")
////    public ResponseEntity<Resource> getFileContent(@PathVariable Long contentId) {
////        byte[] fileContent = kuppiService.getFileContent(contentId);
////        KuppiContent content = kuppiService.getContentById(contentId);
////
////        ByteArrayResource resource = new ByteArrayResource(fileContent);
////
////        return ResponseEntity.ok()
////                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + content.getFileName() + "\"")
////                .contentType(MediaType.parseMediaType(content.getContentType()))
////                .contentLength(fileContent.length)
////                .body(resource);
////    }
////
////    // src/main/java/com/example/demo/controller/KuppiController.java
////    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
////    @PreAuthorize("hasRole('TUTOR')")
////    public ResponseEntity<Kuppi> createKuppi(
////            @RequestPart("kuppi") @Valid KuppiDto kuppiDto,
////            @RequestPart(value = "contents", required = false) List<KuppiContentDto> contentDtos,
////            HttpServletRequest request) {
////
////        // Get the current user (tutor)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        // Set the tutor ID to the current user
////        kuppiDto.setTutorId(currentUser.getId());
////
////        // Set academic information from tutor's profile
////        Tutor tutor = (Tutor) currentUser;
////        kuppiDto.setUniversityId(tutor.getUniversity().getId());
////        kuppiDto.setDepartmentId(tutor.getDepartment().getId());
////        kuppiDto.setDegreeId(tutor.getDegree().getId());
////        kuppiDto.setAcademicYear(tutor.getAcademicYear());
////
////        Kuppi kuppi = kuppiService.createKuppi(kuppiDto, contentDtos, null); // No files
////        return ResponseEntity.ok(kuppi);
////    }
//
//    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<Kuppi> createKuppi(
//            @RequestPart("kuppi") @Valid KuppiDto kuppiDto,
//            @RequestPart(value = "contents", required = false) List<KuppiContentDto> contentDtos,
//            @RequestPart(value = "image", required = false) MultipartFile imageFile,
//            HttpServletRequest request) {
//
//        // Get the current user (tutor)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Set the tutor ID to the current user
//        kuppiDto.setTutorId(currentUser.getId());
//
//        // Set academic information from tutor's profile
//        Tutor tutor = (Tutor) currentUser;
//        kuppiDto.setUniversityId(tutor.getUniversity().getId());
//        kuppiDto.setDepartmentId(tutor.getDepartment().getId());
//        kuppiDto.setDegreeId(tutor.getDegree().getId());
//        kuppiDto.setAcademicYear(tutor.getAcademicYear());
//
//        try {
//            Kuppi kuppi = kuppiService.createKuppi(kuppiDto, contentDtos, imageFile);
//            return ResponseEntity.ok(kuppi);
//        } catch (IOException e) {
//            throw new RuntimeException("Failed to upload image", e);
//        }
//    }
//
////
////    // src/main/java/com/example/demo/controller/KuppiController.java
////    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
////    @PreAuthorize("hasRole('TUTOR')")
////    public ResponseEntity<Kuppi> updateKuppi(
////            @PathVariable Long id,
////            @RequestPart("kuppi") @Valid KuppiDto kuppiDto,
////            @RequestPart(value = "contents", required = false) List<KuppiContentDto> contentDtos,
////            HttpServletRequest request) {
////
////        // Get the current user (tutor)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        // Check if the tutor is the owner of the kuppi
////        Kuppi existingKuppi = kuppiService.getKuppiById(id);
////        if (!existingKuppi.getTutor().getId().equals(currentUser.getId())) {
////            throw new RuntimeException("You can only update your own Kuppis");
////        }
////
////        // Set the tutor ID to the current user
////        kuppiDto.setTutorId(currentUser.getId());
////
////        // Set academic information from tutor's profile
////        Tutor tutor = (Tutor) currentUser;
////        kuppiDto.setUniversityId(tutor.getUniversity().getId());
////        kuppiDto.setDepartmentId(tutor.getDepartment().getId());
////        kuppiDto.setDegreeId(tutor.getDegree().getId());
////        kuppiDto.setAcademicYear(tutor.getAcademicYear());
////
////        Kuppi kuppi = kuppiService.updateKuppi(id, kuppiDto, contentDtos, null); // No files
////        return ResponseEntity.ok(kuppi);
////    }
//
//    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<Kuppi> updateKuppi(
//            @PathVariable Long id,
//            @RequestPart("kuppi") @Valid KuppiDto kuppiDto,
//            @RequestPart(value = "contents", required = false) List<KuppiContentDto> contentDtos,
//            @RequestPart(value = "image", required = false) MultipartFile imageFile,
//            HttpServletRequest request) {
//
//        // Get the current user (tutor)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Check if the tutor is the owner of the kuppi
//        Kuppi existingKuppi = kuppiService.getKuppiById(id);
//        if (!existingKuppi.getTutor().getId().equals(currentUser.getId())) {
//            throw new RuntimeException("You can only update your own Kuppis");
//        }
//
//        // Set the tutor ID to the current user
//        kuppiDto.setTutorId(currentUser.getId());
//
//        // Set academic information from tutor's profile
//        Tutor tutor = (Tutor) currentUser;
//        kuppiDto.setUniversityId(tutor.getUniversity().getId());
//        kuppiDto.setDepartmentId(tutor.getDepartment().getId());
//        kuppiDto.setDegreeId(tutor.getDegree().getId());
//        kuppiDto.setAcademicYear(tutor.getAcademicYear());
//
//        try {
//            Kuppi kuppi = kuppiService.updateKuppi(id, kuppiDto, contentDtos, imageFile);
//            return ResponseEntity.ok(kuppi);
//        } catch (IOException e) {
//            throw new RuntimeException("Failed to upload image", e);
//        }
//    }
//
////    @GetMapping("/{id}/view")
////    public ResponseEntity<KuppiViewDto> getKuppiView(@PathVariable Long id) {
////        Kuppi kuppi = kuppiService.getKuppiById(id);
////        return ResponseEntity.ok(mapToViewDto(kuppi));
////    }
//
//    @GetMapping("/{id}/view")
//    public ResponseEntity<KuppiViewDto> getKuppiView(@PathVariable Long id) {
//        Kuppi kuppi = kuppiService.getKuppiById(id);
//        KuppiViewDto dto = kuppiService.mapToViewDto(kuppi);   // ← correct
//        return ResponseEntity.ok(dto);
//    }
//
//    @GetMapping("/tutor/me")
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<List<Kuppi>> getMyKuppis(HttpServletRequest request) {
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        if (currentUser.getRole() != Role.TUTOR) {
//            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only tutors can access this");
//        }
//
//        List<Kuppi> kuppis = kuppiRepository.findByTutor(currentUser);
//        return ResponseEntity.ok(kuppis);
//    }
//
//
//}
//
// src/main/java/com/example/demo/controller/KuppiController.java
package com.example.demo.controller;

import com.example.demo.dto.KuppiContentDto;
import com.example.demo.dto.KuppiDto;
import com.example.demo.dto.KuppiResponseDto;
import com.example.demo.dto.KuppiViewDto;
import com.example.demo.entity.*;
import com.example.demo.repository.KuppiRepository;
import com.example.demo.service.AuthService;
import com.example.demo.service.KuppiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/kuppis")
public class KuppiController {
    @Autowired
    private KuppiService kuppiService;

    @Autowired
    private AuthService authService;

    @Autowired
    private KuppiRepository kuppiRepository;

    @GetMapping
    public ResponseEntity<List<Kuppi>> getAllKuppis() {
        List<Kuppi> kuppis = kuppiService.getApprovedKuppis();
        return ResponseEntity.ok(kuppis);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<Kuppi> getKuppiById(@PathVariable Long id, HttpServletRequest request) {
        // Get current user
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        Kuppi kuppi = kuppiService.getKuppiById(id);

        // Extra security: only owner can view their own Kuppi details for editing
        if (!kuppi.getTutor().getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "You can only view/edit your own Kuppis");
        }

        return ResponseEntity.ok(kuppi);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Kuppi>> getKuppisByFilters(
            @RequestParam Long universityId,
            @RequestParam Long degreeId,
            @RequestParam Integer academicYear) {
        List<Kuppi> kuppis = kuppiService.getKuppisByFilters(universityId, degreeId, academicYear);
        return ResponseEntity.ok(kuppis);
    }

    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<List<Kuppi>> getKuppisBySubject(@PathVariable Long subjectId) {
        List<Kuppi> kuppis = kuppiService.getKuppisBySubject(subjectId);
        return ResponseEntity.ok(kuppis);
    }

    @GetMapping("/tutor/{tutorId}")
    @PreAuthorize("hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<Kuppi>> getKuppisByTutor(@PathVariable Long tutorId) {
        List<Kuppi> kuppis = kuppiService.getKuppisByTutor(tutorId);
        return ResponseEntity.ok(kuppis);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<Kuppi> createKuppi(
            @RequestPart("kuppi") @Valid KuppiDto kuppiDto,
            @RequestPart(value = "contents", required = false) List<KuppiContentDto> contentDtos,
            @RequestPart(value = "image", required = false) MultipartFile imageFile,
            HttpServletRequest request) {

        // Get the current user (tutor)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Set the tutor ID to the current user
        kuppiDto.setTutorId(currentUser.getId());

        // Set academic information from tutor's profile
        Tutor tutor = (Tutor) currentUser;
        kuppiDto.setUniversityId(tutor.getUniversity().getId());
        kuppiDto.setDepartmentId(tutor.getDepartment().getId());
        kuppiDto.setDegreeId(tutor.getDegree().getId());
        kuppiDto.setAcademicYear(tutor.getAcademicYear());

        try {
            Kuppi kuppi = kuppiService.createKuppi(kuppiDto, contentDtos, imageFile);
            return ResponseEntity.ok(kuppi);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload image", e);
        }
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<Kuppi> updateKuppi(
            @PathVariable Long id,
            @RequestPart("kuppi") @Valid KuppiDto kuppiDto,
            @RequestPart(value = "contents", required = false) List<KuppiContentDto> contentDtos,
            @RequestPart(value = "image", required = false) MultipartFile imageFile,
            HttpServletRequest request) {

        // Get the current user (tutor)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Check if the tutor is the owner of the kuppi
        Kuppi existingKuppi = kuppiService.getKuppiById(id);
        if (!existingKuppi.getTutor().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only update your own Kuppis");
        }

        // Set the tutor ID to the current user
        kuppiDto.setTutorId(currentUser.getId());

        // Set academic information from tutor's profile
        Tutor tutor = (Tutor) currentUser;
        kuppiDto.setUniversityId(tutor.getUniversity().getId());
        kuppiDto.setDepartmentId(tutor.getDepartment().getId());
        kuppiDto.setDegreeId(tutor.getDegree().getId());
        kuppiDto.setAcademicYear(tutor.getAcademicYear());

        try {
            Kuppi kuppi = kuppiService.updateKuppi(id, kuppiDto, contentDtos, imageFile);
            return ResponseEntity.ok(kuppi);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload image", e);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<Void> deleteKuppi(@PathVariable Long id, HttpServletRequest request) {
        // Get the current user (tutor)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Check if the tutor is the owner of the kuppi
        Kuppi existingKuppi = kuppiService.getKuppiById(id);
        if (!existingKuppi.getTutor().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You can only delete your own Kuppis");
        }

        kuppiService.deleteKuppi(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/contents")
    public ResponseEntity<List<KuppiContent>> getKuppiContents(@PathVariable Long id) {
        List<KuppiContent> contents = kuppiService.getKuppiContents(id);
        return ResponseEntity.ok(contents);
    }

    @GetMapping("/{id}/view")
    public ResponseEntity<KuppiViewDto> getKuppiView(@PathVariable Long id) {
        Kuppi kuppi = kuppiService.getKuppiById(id);
        KuppiViewDto dto = kuppiService.mapToViewDto(kuppi);
        return ResponseEntity.ok(dto);
    }

//    @GetMapping("/tutor/me")
//    @PreAuthorize("hasRole('TUTOR')")
//    public ResponseEntity<List<Kuppi>> getMyKuppis(HttpServletRequest request) {
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        if (currentUser.getRole() != Role.TUTOR) {
//            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only tutors can access this");
//        }
//
//        List<Kuppi> kuppis = kuppiRepository.findByTutor(currentUser);
//        return ResponseEntity.ok(kuppis);
//    }

    @GetMapping("/tutor/me")
    @PreAuthorize("hasRole('TUTOR')")
    public ResponseEntity<List<KuppiResponseDto>> getMyKuppis(HttpServletRequest request) {
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        if (currentUser.getRole() != Role.TUTOR) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only tutors can access this");
        }

        List<Kuppi> kuppis = kuppiRepository.findByTutor(currentUser);

        // Convert to DTOs to avoid circular references
        List<KuppiResponseDto> kuppiDtos = kuppis.stream()
                .map(kuppiService::mapToDto)
                .toList();

        return ResponseEntity.ok(kuppiDtos);
    }
}

