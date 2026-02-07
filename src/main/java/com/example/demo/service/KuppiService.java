package com.example.demo.service;

import com.example.demo.dto.KuppiContentDto;
import com.example.demo.dto.KuppiDto;
import com.example.demo.dto.KuppiResponseDto;
import com.example.demo.dto.KuppiViewDto;
import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class KuppiService {
    @Autowired
    private KuppiRepository kuppiRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private KuppiContentRepository kuppiContentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UniversityRepository universityRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private DegreeRepository degreeRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    public List<Kuppi> getAllKuppis() {
        return kuppiRepository.findAll();
    }
    public KuppiService(KuppiRepository kuppiRepository) {
        this.kuppiRepository = kuppiRepository;
    }

    public List<KuppiResponseDto> getPendingKuppiDtos() {
        return kuppiRepository.findByStatus(Kuppi.KuppiStatus.PENDING)
                .stream()
                .map(this::mapToDto)
                .toList();
    }


    public List<Kuppi> getKuppisByTutor(Long tutorId) {
        User tutor = userRepository.findById(tutorId)
                .orElseThrow(() -> new RuntimeException("Tutor not found"));
        return kuppiRepository.findByTutor(tutor);
    }

    public List<Kuppi> getPendingKuppis() {
        return kuppiRepository.findByStatus(Kuppi.KuppiStatus.PENDING);
    }

    public List<Kuppi> getApprovedKuppis() {
        return kuppiRepository.findByStatus(Kuppi.KuppiStatus.APPROVED);
    }

    public List<Kuppi> getKuppisByFilters(Long universityId, Long degreeId, Integer academicYear) {
        return kuppiRepository.findApprovedKuppisByFilters(
                Kuppi.KuppiStatus.APPROVED, universityId, degreeId, academicYear);
    }

    public List<Kuppi> getKuppisBySubject(Long subjectId) {
        return kuppiRepository.findApprovedKuppisBySubject(subjectId, Kuppi.KuppiStatus.APPROVED);
    }

    public Kuppi getKuppiById(Long id) {
        return kuppiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kuppi not found with id: " + id));
    }

    // Add this method to get content by ID
    public KuppiContent getContentById(Long contentId) {
        return kuppiContentRepository.findById(contentId)
                .orElseThrow(() -> new RuntimeException("Content not found with id: " + contentId));
    }
//
//    @Transactional
//    public Kuppi createKuppi(KuppiDto kuppiDto, List<KuppiContentDto> contentDtos, List<MultipartFile> files) {
//        Kuppi kuppi = new Kuppi();
//        kuppi.setTitle(kuppiDto.getTitle());
//        kuppi.setDescription(kuppiDto.getDescription());
//        kuppi.setPrice(kuppiDto.getPrice());
//        kuppi.setAcademicYear(kuppiDto.getAcademicYear());
//        kuppi.setStatus(Kuppi.KuppiStatus.PENDING);
//
//        // Set related entities
//        User tutor = userRepository.findById(kuppiDto.getTutorId())
//                .orElseThrow(() -> new RuntimeException("Tutor not found"));
//        kuppi.setTutor(tutor);
//
//        University university = universityRepository.findById(kuppiDto.getUniversityId())
//                .orElseThrow(() -> new RuntimeException("University not found"));
//        kuppi.setUniversity(university);
//
//        Department department = departmentRepository.findById(kuppiDto.getDepartmentId())
//                .orElseThrow(() -> new RuntimeException("Department not found"));
//        kuppi.setDepartment(department);
//
//        Degree degree = degreeRepository.findById(kuppiDto.getDegreeId())
//                .orElseThrow(() -> new RuntimeException("Degree not found"));
//        kuppi.setDegree(degree);
//
//        Subject subject = subjectRepository.findById(kuppiDto.getSubjectId())
//                .orElseThrow(() -> new RuntimeException("Subject not found"));
//        kuppi.setSubject(subject);
//
//        // Save the kuppi first
//        Kuppi savedKuppi = kuppiRepository.save(kuppi);
//
//        // Add content if provided
//        if (contentDtos != null && !contentDtos.isEmpty()) {
//            for (int i = 0; i < contentDtos.size(); i++) {
//                KuppiContentDto contentDto = contentDtos.get(i);
//                MultipartFile file = files != null && i < files.size() ? files.get(i) : null;
//
//                KuppiContent content = new KuppiContent();
//                content.setKuppi(savedKuppi);
//                content.setType(KuppiContent.ContentType.valueOf(contentDto.getType()));
//                content.setTitle(contentDto.getTitle());
//                content.setUrl(contentDto.getUrl());
//
//                // Handle file upload
//                if (file != null && !file.isEmpty()) {
//                    try {
//                        content.setFileData(file.getBytes());
//                        content.setFileName(file.getOriginalFilename());
//                        content.setFileSize(file.getSize());
//                        content.setContentType(file.getContentType());
//                    } catch (IOException e) {
//                        throw new RuntimeException("Failed to store file", e);
//                    }
//                }
//
//                kuppiContentRepository.save(content);
//            }
//        }
//
//        return savedKuppi;
//    }

    // src/main/java/com/example/demo/service/KuppiService.java
    @Transactional
    public Kuppi createKuppi(KuppiDto kuppiDto, List<KuppiContentDto> contentDtos, List<MultipartFile> files) {
        Kuppi kuppi = new Kuppi();
        kuppi.setTitle(kuppiDto.getTitle());
        kuppi.setDescription(kuppiDto.getDescription());
        kuppi.setPrice(kuppiDto.getPrice());
        kuppi.setAcademicYear(kuppiDto.getAcademicYear());
        kuppi.setStatus(Kuppi.KuppiStatus.PENDING);

        // Set related entities
        User tutor = userRepository.findById(kuppiDto.getTutorId())
                .orElseThrow(() -> new RuntimeException("Tutor not found"));
        kuppi.setTutor(tutor);

        University university = universityRepository.findById(kuppiDto.getUniversityId())
                .orElseThrow(() -> new RuntimeException("University not found"));
        kuppi.setUniversity(university);

        Department department = departmentRepository.findById(kuppiDto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
        kuppi.setDepartment(department);

        Degree degree = degreeRepository.findById(kuppiDto.getDegreeId())
                .orElseThrow(() -> new RuntimeException("Degree not found"));
        kuppi.setDegree(degree);

        Subject subject = subjectRepository.findById(kuppiDto.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        kuppi.setSubject(subject);

        // Save the kuppi first
        Kuppi savedKuppi = kuppiRepository.save(kuppi);

        // Add content if provided
        if (contentDtos != null && !contentDtos.isEmpty()) {
            for (KuppiContentDto contentDto : contentDtos) {
                KuppiContent content = new KuppiContent();
                content.setKuppi(savedKuppi);
                content.setType(KuppiContent.ContentType.valueOf(contentDto.getType()));
                content.setTitle(contentDto.getTitle());
                content.setTextDescription(contentDto.getTextDescription());
                content.setUrl(contentDto.getUrl());

                kuppiContentRepository.save(content);
            }
        }

        return savedKuppi;
    }

//    @Transactional
//    public Kuppi updateKuppi(Long id, KuppiDto kuppiDto, List<KuppiContentDto> contentDtos, List<MultipartFile> files) {
//        Kuppi kuppi = getKuppiById(id);
//
//        // Update basic fields
//        kuppi.setTitle(kuppiDto.getTitle());
//        kuppi.setDescription(kuppiDto.getDescription());
//        kuppi.setPrice(kuppiDto.getPrice());
//        kuppi.setAcademicYear(kuppiDto.getAcademicYear());
//
//        // Update related entities if changed
//        if (!kuppi.getUniversity().getId().equals(kuppiDto.getUniversityId())) {
//            University university = universityRepository.findById(kuppiDto.getUniversityId())
//                    .orElseThrow(() -> new RuntimeException("University not found"));
//            kuppi.setUniversity(university);
//        }
//
//        if (!kuppi.getDepartment().getId().equals(kuppiDto.getDepartmentId())) {
//            Department department = departmentRepository.findById(kuppiDto.getDepartmentId())
//                    .orElseThrow(() -> new RuntimeException("Department not found"));
//            kuppi.setDepartment(department);
//        }
//
//        if (!kuppi.getDegree().getId().equals(kuppiDto.getDegreeId())) {
//            Degree degree = degreeRepository.findById(kuppiDto.getDegreeId())
//                    .orElseThrow(() -> new RuntimeException("Degree not found"));
//            kuppi.setDegree(degree);
//        }
//
//        if (!kuppi.getSubject().getId().equals(kuppiDto.getSubjectId())) {
//            Subject subject = subjectRepository.findById(kuppiDto.getSubjectId())
//                    .orElseThrow(() -> new RuntimeException("Subject not found"));
//            kuppi.setSubject(subject);
//        }
//
//        // Reset status to pending if major changes were made
//        kuppi.setStatus(Kuppi.KuppiStatus.PENDING);
//
//        // Save the updated kuppi
//        Kuppi savedKuppi = kuppiRepository.save(kuppi);
//
//        // Update content if provided
//        if (contentDtos != null && !contentDtos.isEmpty()) {
//            // Remove existing content
//            kuppiContentRepository.deleteByKuppi(savedKuppi);
//
//            // Add new content
//            for (int i = 0; i < contentDtos.size(); i++) {
//                KuppiContentDto contentDto = contentDtos.get(i);
//                MultipartFile file = files != null && i < files.size() ? files.get(i) : null;
//
//                KuppiContent content = new KuppiContent();
//                content.setKuppi(savedKuppi);
//                content.setType(KuppiContent.ContentType.valueOf(contentDto.getType()));
//                content.setTitle(contentDto.getTitle());
//                content.setUrl(contentDto.getUrl());
//
//                // Handle file upload
//                if (file != null && !file.isEmpty()) {
//                    try {
//                        content.setFileData(file.getBytes());
//                        content.setFileName(file.getOriginalFilename());
//                        content.setFileSize(file.getSize());
//                        content.setContentType(file.getContentType());
//                    } catch (IOException e) {
//                        throw new RuntimeException("Failed to store file", e);
//                    }
//                }
//
//                kuppiContentRepository.save(content);
//            }
//        }
//
//        return savedKuppi;
//    }


    // src/main/java/com/example/demo/service/KuppiService.java
    @Transactional
    public Kuppi updateKuppi(Long id, KuppiDto kuppiDto, List<KuppiContentDto> contentDtos, List<MultipartFile> files) {
        Kuppi kuppi = getKuppiById(id);

        // Update basic fields
        kuppi.setTitle(kuppiDto.getTitle());
        kuppi.setDescription(kuppiDto.getDescription());
        kuppi.setPrice(kuppiDto.getPrice());
        kuppi.setAcademicYear(kuppiDto.getAcademicYear());

        // Update subject if changed
        if (!kuppi.getSubject().getId().equals(kuppiDto.getSubjectId())) {
            Subject subject = subjectRepository.findById(kuppiDto.getSubjectId())
                    .orElseThrow(() -> new RuntimeException("Subject not found"));
            kuppi.setSubject(subject);
        }

        // Reset status to pending if major changes were made
        kuppi.setStatus(Kuppi.KuppiStatus.PENDING);

        // Save the updated kuppi
        Kuppi savedKuppi = kuppiRepository.save(kuppi);

        // Update content if provided
        if (contentDtos != null && !contentDtos.isEmpty()) {
            // Remove existing content
            kuppiContentRepository.deleteByKuppi(savedKuppi);

            // Add new content
            for (KuppiContentDto contentDto : contentDtos) {
                KuppiContent content = new KuppiContent();
                content.setKuppi(savedKuppi);
                content.setType(KuppiContent.ContentType.valueOf(contentDto.getType()));
                content.setTitle(contentDto.getTitle());
                content.setTextDescription(contentDto.getTextDescription());
                content.setUrl(contentDto.getUrl());

                kuppiContentRepository.save(content);
            }
        }

        return savedKuppi;
    }
    public void approveKuppi(Long id) {
        Kuppi kuppi = getKuppiById(id);
        kuppi.setStatus(Kuppi.KuppiStatus.APPROVED);
        kuppiRepository.save(kuppi);
    }

    public void rejectKuppi(Long id) {
        Kuppi kuppi = getKuppiById(id);
        kuppi.setStatus(Kuppi.KuppiStatus.REJECTED);
        kuppiRepository.save(kuppi);
    }

    public void deleteKuppi(Long id) {
        Kuppi kuppi = getKuppiById(id);
        kuppiRepository.delete(kuppi);
    }

    public List<KuppiContent> getKuppiContents(Long kuppiId) {
        Kuppi kuppi = getKuppiById(kuppiId);
        return kuppiContentRepository.findByKuppi(kuppi);
    }

//    public byte[] getFileContent(Long contentId) {
//        KuppiContent content = kuppiContentRepository.findById(contentId)
//                .orElseThrow(() -> new RuntimeException("Content not found"));
//        return content.getFileData();
//    }


    private KuppiResponseDto mapToDto(Kuppi kuppi) {

        KuppiResponseDto dto = new KuppiResponseDto();

        dto.setId(kuppi.getId());
        dto.setTitle(kuppi.getTitle());
        dto.setDescription(kuppi.getDescription());
        dto.setPrice(kuppi.getPrice());
        dto.setAcademicYear(kuppi.getAcademicYear());
        dto.setStatus(kuppi.getStatus().name());

        // ✅ ADD THESE TWO LINES
        if (kuppi.getTutor() != null) {
            dto.setTutorId(kuppi.getTutor().getId());
            dto.setTutorFullName(kuppi.getTutor().getFullName());
        }

        dto.setContents(
                kuppi.getContents().stream().map(c -> {
                    KuppiContentDto cd = new KuppiContentDto();
                    cd.setId(c.getId());
                    cd.setTitle(c.getTitle());
                    cd.setType(c.getType().name());
                    cd.setUrl(c.getUrl());
                    return cd;
                }).toList()
        );
        // Calculate average rating
        List<Review> reviews = reviewRepository.findByKuppi(kuppi);
        if (!reviews.isEmpty()) {
            double average = reviews.stream()
                    .mapToInt(Review::getRating)
                    .average()
                    .orElse(0.0);
            dto.setAverageRating(average);
            dto.setRatingCount(reviews.size());
        } else {
            dto.setAverageRating(0.0);
            dto.setRatingCount(0);
        }

        return dto;
    }

    // In KuppiService.java

    public KuppiViewDto mapToViewDto(Kuppi kuppi) {
        KuppiViewDto dto = new KuppiViewDto();

        dto.setId(kuppi.getId());
        dto.setTitle(kuppi.getTitle());
        dto.setDescription(kuppi.getDescription());
        dto.setPrice(kuppi.getPrice());
        dto.setAcademicYear(kuppi.getAcademicYear());
        dto.setStatus(kuppi.getStatus() != null ? kuppi.getStatus().name() : null);

        // Tutor info
        if (kuppi.getTutor() != null) {
            dto.setTutorId(kuppi.getTutor().getId());
            dto.setTutorFullName(kuppi.getTutor().getFullName());
            // If you have firstName + lastName instead:
            // dto.setTutorFullName(kuppi.getTutor().getFirstName() + " " + kuppi.getTutor().getLastName());
        }

        // Academic info – flattened
        if (kuppi.getUniversity() != null) {
            dto.setUniversityName(kuppi.getUniversity().getName());
        }
        if (kuppi.getDepartment() != null) {
            dto.setDepartmentName(kuppi.getDepartment().getName());
        }
        if (kuppi.getDegree() != null) {
            dto.setDegreeName(kuppi.getDegree().getName());
        }
        if (kuppi.getSubject() != null) {
            dto.setSubjectName(kuppi.getSubject().getName());
        }

        // Contents
        if (kuppi.getContents() != null) {
            List<KuppiContentDto> contentDtos = kuppi.getContents().stream()
                    .map(content -> {
                        KuppiContentDto cd = new KuppiContentDto();
                        cd.setId(content.getId());
                        cd.setTitle(content.getTitle());
                        cd.setType(content.getType() != null ? content.getType().name() : null);
                        cd.setUrl(content.getUrl());
                        cd.setTextDescription(content.getTextDescription());
                        return cd;
                    })
                    .toList();
            dto.setContents(contentDtos);
        }

        return dto;
    }

// Add these methods to your existing KuppiService class

    public List<KuppiViewDto> getKuppisByUniversityAndYear(Long universityId, Integer academicYear) {
        List<Kuppi> kuppis = kuppiRepository.findApprovedKuppisByUniversityAndYear(
                Kuppi.KuppiStatus.APPROVED,
                universityId,
                academicYear
        );

        return kuppis.stream()
                .map(this::mapToViewDto)
                .toList();
    }

//    public List<KuppiViewDto> getKuppisByFilters(
//            Long universityId,
//            Long degreeId,
//            Integer academicYear,
//            Long subjectId) {
//
//        List<Kuppi> kuppis;
//
//        if (subjectId != null) {
//            // If subject is specified, get kuppis by subject
//            kuppis = kuppiRepository.findApprovedKuppisBySubject(subjectId, Kuppi.KuppiStatus.APPROVED);
//        } else if (universityId != null && degreeId != null && academicYear != null) {
//            // If all filters are specified
//            kuppis = kuppiRepository.findApprovedKuppisByFilters(
//                    Kuppi.KuppiStatus.APPROVED,
//                    universityId,
//                    degreeId,
//                    academicYear
//            );
//        } else if (universityId != null) {
//            // If only university is specified
//            kuppis = kuppiRepository.findApprovedKuppisByUniversity(universityId, Kuppi.KuppiStatus.APPROVED);
//        } else {
//            // If no filters, get all approved kuppis
//            kuppis = kuppiRepository.findByStatus(Kuppi.KuppiStatus.APPROVED);
//        }
//
//        return kuppis.stream()
//                .map(this::mapToViewDto)
//                .toList();
//    }

    public List<KuppiViewDto> getKuppisByFilters(
            Long universityId,
            Long degreeId,
            Integer academicYear,
            Long subjectId) {

        List<Kuppi> kuppis;

        if (subjectId != null) {
            // 1️⃣ Filter by subject (APPROVED only)
            kuppis = kuppiRepository.findApprovedKuppisBySubject(
                    subjectId,
                    Kuppi.KuppiStatus.APPROVED
            );

        } else if (universityId != null && degreeId != null && academicYear != null) {
            // 2️⃣ Filter by university + degree + academic year
            kuppis = kuppiRepository.findApprovedKuppisByFilters(
                    Kuppi.KuppiStatus.APPROVED,
                    universityId,
                    degreeId,
                    academicYear
            );

        } else if (universityId != null) {
            // 3️⃣ Filter by university only
            kuppis = kuppiRepository.findApprovedKuppisByUniversity(
                    Kuppi.KuppiStatus.APPROVED,
                    universityId
            );

        } else {
            // 4️⃣ No filters → get all approved kuppis
            kuppis = kuppiRepository.findByStatus(Kuppi.KuppiStatus.APPROVED);
        }

        return kuppis.stream()
                .map(this::mapToViewDto)
                .toList();
    }





}
