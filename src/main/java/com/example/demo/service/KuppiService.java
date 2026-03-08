package com.example.demo.service;

import com.example.demo.dto.*;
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

    @Autowired
    private CloudinaryService cloudinaryService;


    @Autowired
    private EnrollmentRepository enrollmentRepository;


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

//    // src/main/java/com/example/demo/service/KuppiService.java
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
//            for (KuppiContentDto contentDto : contentDtos) {
//                KuppiContent content = new KuppiContent();
//                content.setKuppi(savedKuppi);
//                content.setType(KuppiContent.ContentType.valueOf(contentDto.getType()));
//                content.setTitle(contentDto.getTitle());
//                content.setTextDescription(contentDto.getTextDescription());
//                content.setUrl(contentDto.getUrl());
//
//                kuppiContentRepository.save(content);
//            }
//        }
//
//        return savedKuppi;
//    }

    // Update the createKuppi method
    @Transactional
    public Kuppi createKuppi(KuppiDto kuppiDto, List<KuppiContentDto> contentDtos, MultipartFile imageFile) throws IOException {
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

        // Upload image if provided
        if (imageFile != null && !imageFile.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(imageFile, "kuppis");
            kuppi.setImageUrl(imageUrl);
        }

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


//    // src/main/java/com/example/demo/service/KuppiService.java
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
//        // Update subject if changed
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
//            for (KuppiContentDto contentDto : contentDtos) {
//                KuppiContent content = new KuppiContent();
//                content.setKuppi(savedKuppi);
//                content.setType(KuppiContent.ContentType.valueOf(contentDto.getType()));
//                content.setTitle(contentDto.getTitle());
//                content.setTextDescription(contentDto.getTextDescription());
//                content.setUrl(contentDto.getUrl());
//
//                kuppiContentRepository.save(content);
//            }
//        }
//
//        return savedKuppi;
//    }
// Update the updateKuppi method
//@Transactional
//public Kuppi updateKuppi(Long id, KuppiDto kuppiDto, List<KuppiContentDto> contentDtos, MultipartFile imageFile) throws IOException {
//    Kuppi kuppi = getKuppiById(id);
//
//    // Update basic fields
//    kuppi.setTitle(kuppiDto.getTitle());
//    kuppi.setDescription(kuppiDto.getDescription());
//    kuppi.setPrice(kuppiDto.getPrice());
//    kuppi.setAcademicYear(kuppiDto.getAcademicYear());
//
//    // Update subject if changed
//    if (!kuppi.getSubject().getId().equals(kuppiDto.getSubjectId())) {
//        Subject subject = subjectRepository.findById(kuppiDto.getSubjectId())
//                .orElseThrow(() -> new RuntimeException("Subject not found"));
//        kuppi.setSubject(subject);
//    }
//
//    // Upload new image if provided
//    if (imageFile != null && !imageFile.isEmpty()) {
//        String imageUrl = cloudinaryService.uploadImage(imageFile, "kuppis");
//        kuppi.setImageUrl(imageUrl);
//    }
//
//    // Reset status to pending if major changes were made
//    kuppi.setStatus(Kuppi.KuppiStatus.PENDING);
//
//    // Save the updated kuppi
//    Kuppi savedKuppi = kuppiRepository.save(kuppi);
//
//    // Update content if provided
//    if (contentDtos != null && !contentDtos.isEmpty()) {
//        // Remove existing content
//        kuppiContentRepository.deleteByKuppi(savedKuppi);
//
//        // Add new content
//        for (KuppiContentDto contentDto : contentDtos) {
//            KuppiContent content = new KuppiContent();
//            content.setKuppi(savedKuppi);
//            content.setType(KuppiContent.ContentType.valueOf(contentDto.getType()));
//            content.setTitle(contentDto.getTitle());
//            content.setTextDescription(contentDto.getTextDescription());
//            content.setUrl(contentDto.getUrl());
//
//            kuppiContentRepository.save(content);
//        }
//    }
//
//    return savedKuppi;
//}

    @Transactional
    public Kuppi updateKuppi(Long id, KuppiDto kuppiDto, List<KuppiContentDto> contentDtos, MultipartFile imageFile) throws IOException {
        Kuppi kuppi = getKuppiById(id);

        // Store original status for logging
        Kuppi.KuppiStatus originalStatus = kuppi.getStatus();
        System.out.println("=== UPDATING KUPPI ===");
        System.out.println("Kuppi ID: " + id);
        System.out.println("Original Status: " + originalStatus);

        // Track if any significant changes that require re-approval were made
        boolean requiresReApproval = false;

        // Check if title changed
        if (!kuppi.getTitle().equals(kuppiDto.getTitle())) {
            requiresReApproval = true;
            System.out.println("Title changed - requires re-approval");
        }

        // Check if description changed
        if (!kuppi.getDescription().equals(kuppiDto.getDescription())) {
            requiresReApproval = true;
            System.out.println("Description changed - requires re-approval");
        }

        // Check if price changed
        if (kuppi.getPrice().compareTo(kuppiDto.getPrice()) != 0) {
            requiresReApproval = true;
            System.out.println("Price changed - requires re-approval");
        }

        // Update basic fields
        kuppi.setTitle(kuppiDto.getTitle());
        kuppi.setDescription(kuppiDto.getDescription());
        kuppi.setPrice(kuppiDto.getPrice());
        kuppi.setAcademicYear(kuppiDto.getAcademicYear());

        // Check if subject changed
        if (!kuppi.getSubject().getId().equals(kuppiDto.getSubjectId())) {
            requiresReApproval = true;
            System.out.println("Subject changed from " + kuppi.getSubject().getId() + " to " + kuppiDto.getSubjectId() + " - requires re-approval");
            Subject subject = subjectRepository.findById(kuppiDto.getSubjectId())
                    .orElseThrow(() -> new RuntimeException("Subject not found"));
            kuppi.setSubject(subject);
        }

        // Handle image upload - ONLY change status if there was a previous image and it's being changed
        // But we don't consider image changes as requiring re-approval
        if (imageFile != null && !imageFile.isEmpty()) {
            System.out.println("Image changed - does NOT require re-approval");
            String imageUrl = cloudinaryService.uploadImage(imageFile, "kuppis");
            kuppi.setImageUrl(imageUrl);
        }

        // Check if contents structure changed (not just content, but actual content items)
        boolean contentsChanged = false;
        if (contentDtos != null) {
            // Get existing contents
            List<KuppiContent> existingContents = kuppiContentRepository.findByKuppi(kuppi);

            // If the number of content items changed
            if (existingContents.size() != contentDtos.size()) {
                contentsChanged = true;
                System.out.println("Number of content items changed from " + existingContents.size() + " to " + contentDtos.size());
            } else {
                // Check if any content item's title or type or textDescription changed
                for (int i = 0; i < contentDtos.size(); i++) {
                    KuppiContentDto newContent = contentDtos.get(i);
                    if (i < existingContents.size()) {
                        KuppiContent existingContent = existingContents.get(i);
                        if (!existingContent.getTitle().equals(newContent.getTitle()) ||
                                !existingContent.getType().name().equals(newContent.getType()) ||
                                (existingContent.getTextDescription() != null && !existingContent.getTextDescription().equals(newContent.getTextDescription())) ||
                                (existingContent.getUrl() != null && !existingContent.getUrl().equals(newContent.getUrl()))) {
                            contentsChanged = true;
                            System.out.println("Content item " + i + " content changed");
                            break;
                        }
                    }
                }
            }

            if (contentsChanged) {
                requiresReApproval = true;
                System.out.println("Content structure changed - requires re-approval");
            } else {
                System.out.println("Content structure unchanged - no re-approval needed");
            }
        }

        // IMPORTANT: Only reset status to pending if it was APPROVED AND requires re-approval
        if (originalStatus == Kuppi.KuppiStatus.APPROVED) {
            if (requiresReApproval) {
                System.out.println("APPROVED kuppi with changes requiring re-approval - setting to PENDING");
                kuppi.setStatus(Kuppi.KuppiStatus.PENDING);
            } else {
                System.out.println("APPROVED kuppi with only cosmetic changes (image) - keeping APPROVED");
                // Keep the status as APPROVED
                kuppi.setStatus(Kuppi.KuppiStatus.APPROVED);
            }
        } else {
            System.out.println("Kuppi was " + originalStatus + " - keeping same status");
            // Keep the original status (PENDING or REJECTED)
            kuppi.setStatus(originalStatus);
        }

        // Save the updated kuppi
        Kuppi savedKuppi = kuppiRepository.save(kuppi);
        System.out.println("Final Status after update: " + savedKuppi.getStatus());
        System.out.println("=== UPDATE COMPLETE ===");

        // Update content if provided AND if contents actually changed
        if (contentDtos != null && !contentDtos.isEmpty()) {
            // Remove existing content ONLY if we're updating content
            // This will be executed regardless, but we're keeping it as is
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

//    public void approveKuppi(Long id) {
//        Kuppi kuppi = getKuppiById(id);
//        kuppi.setStatus(Kuppi.KuppiStatus.APPROVED);
//        kuppiRepository.save(kuppi);
//    }

//    public AdminKuppiActionResponse approveKuppi(Long id) {
//
//        Kuppi kuppi = getKuppiById(id);
//
//        kuppi.setStatus(Kuppi.KuppiStatus.APPROVED);
//        Kuppi saved = kuppiRepository.save(kuppi);
//
//        KuppiResponseDto dto = mapToDto(saved);
//
//        return new AdminKuppiActionResponse(
//                "Kuppi approved successfully",
//                dto
//        );
//    }

    public KuppiResponseDto approveKuppi(Long id) {

        Kuppi kuppi = getKuppiById(id);

        kuppi.setStatus(Kuppi.KuppiStatus.APPROVED);
        Kuppi saved = kuppiRepository.save(kuppi);

        return mapToDto(saved);
    }

//    public void rejectKuppi(Long id) {
//        Kuppi kuppi = getKuppiById(id);
//        kuppi.setStatus(Kuppi.KuppiStatus.REJECTED);
//        kuppiRepository.save(kuppi);
//    }

//    public AdminKuppiActionResponse rejectKuppi(Long id) {
//
//        Kuppi kuppi = getKuppiById(id);
//
//        kuppi.setStatus(Kuppi.KuppiStatus.REJECTED);
//        Kuppi saved = kuppiRepository.save(kuppi);
//
//        KuppiResponseDto dto = mapToDto(saved);
//
//        return new AdminKuppiActionResponse(
//                "Kuppi rejected successfully",
//                dto
//        );
//    }

    public KuppiResponseDto rejectKuppi(Long id) {

        Kuppi kuppi = getKuppiById(id);

        kuppi.setStatus(Kuppi.KuppiStatus.REJECTED);
        Kuppi saved = kuppiRepository.save(kuppi);

        return mapToDto(saved);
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

//
//    private KuppiResponseDto mapToDto(Kuppi kuppi) {
//
//        KuppiResponseDto dto = new KuppiResponseDto();
//
//        dto.setId(kuppi.getId());
//        dto.setTitle(kuppi.getTitle());
//        dto.setDescription(kuppi.getDescription());
//        dto.setPrice(kuppi.getPrice());
//        dto.setAcademicYear(kuppi.getAcademicYear());
//        dto.setStatus(kuppi.getStatus().name());
//
//        // ✅ ADD THESE TWO LINES
//        if (kuppi.getTutor() != null) {
//            dto.setTutorId(kuppi.getTutor().getId());
//            dto.setTutorFullName(kuppi.getTutor().getFullName());
//        }
//
//        dto.setContents(
//                kuppi.getContents().stream().map(c -> {
//                    KuppiContentDto cd = new KuppiContentDto();
//                    cd.setId(c.getId());
//                    cd.setTitle(c.getTitle());
//                    cd.setType(c.getType().name());
//                    cd.setUrl(c.getUrl());
//                    return cd;
//                }).toList()
//        );
//        // Calculate average rating
//        List<Review> reviews = reviewRepository.findByKuppi(kuppi);
//        if (!reviews.isEmpty()) {
//            double average = reviews.stream()
//                    .mapToInt(Review::getRating)
//                    .average()
//                    .orElse(0.0);
//            dto.setAverageRating(average);
//            dto.setRatingCount(reviews.size());
//        } else {
//            dto.setAverageRating(0.0);
//            dto.setRatingCount(0);
//        }
//
//        return dto;
//    }
//
//
//    // In KuppiService.java - change this method from private to public
//    public KuppiResponseDto mapToDto(Kuppi kuppi) {
//        KuppiResponseDto dto = new KuppiResponseDto();
//
//        dto.setId(kuppi.getId());
//        dto.setTitle(kuppi.getTitle());
//        dto.setDescription(kuppi.getDescription());
//        dto.setPrice(kuppi.getPrice());
//        dto.setAcademicYear(kuppi.getAcademicYear());
//        dto.setStatus(kuppi.getStatus().name());
//        dto.setImageUrl(kuppi.getImageUrl()); // Add this line
//
//        if (kuppi.getTutor() != null) {
//            dto.setTutorId(kuppi.getTutor().getId());
//            dto.setTutorFullName(kuppi.getTutor().getFullName());
//        }
//
//        dto.setContents(
//                kuppi.getContents().stream().map(c -> {
//                    KuppiContentDto cd = new KuppiContentDto();
//                    cd.setId(c.getId());
//                    cd.setTitle(c.getTitle());
//                    cd.setType(c.getType().name());
//                    cd.setUrl(c.getUrl());
//                    cd.setTextDescription(c.getTextDescription());
//                    return cd;
//                }).toList()
//        );
//
////        // Calculate average rating
////        List<Review> reviews = reviewRepository.findByKuppi(kuppi);
////        if (!reviews.isEmpty()) {
////            double average = reviews.stream()
////                    .mapToInt(Review::getRating)
////                    .average()
////                    .orElse(0.0);
////            dto.setAverageRating(average);
////            dto.setRatingCount(reviews.size());
////        } else {
////            dto.setAverageRating(0.0);
////            dto.setRatingCount(0);
////        }
//
//        // Add rating information
//        addRatingInfoToDto(dto, kuppi); // Make sure this line is present
//
//
//        return dto;
//    }

public KuppiResponseDto mapToDto(Kuppi kuppi) {
    KuppiResponseDto dto = new KuppiResponseDto();

    dto.setId(kuppi.getId());
    dto.setTitle(kuppi.getTitle());
    dto.setDescription(kuppi.getDescription());
    dto.setPrice(kuppi.getPrice());
    dto.setAcademicYear(kuppi.getAcademicYear());
    dto.setStatus(kuppi.getStatus().name());
    dto.setImageUrl(kuppi.getImageUrl());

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
                cd.setTextDescription(c.getTextDescription());
                return cd;
            }).toList()
    );

    // Add enrollment count
    int enrollmentCount = enrollmentRepository.findByKuppi(kuppi).size();
    dto.setEnrollments(enrollmentCount);

    // Add rating information
    addRatingInfoToDto(dto, kuppi);

    return dto;
}


    // In KuppiService.java

//    public KuppiViewDto mapToViewDto(Kuppi kuppi) {
//        KuppiViewDto dto = new KuppiViewDto();
//
//        dto.setId(kuppi.getId());
//        dto.setTitle(kuppi.getTitle());
//        dto.setDescription(kuppi.getDescription());
//        dto.setPrice(kuppi.getPrice());
//        dto.setAcademicYear(kuppi.getAcademicYear());
//        dto.setStatus(kuppi.getStatus() != null ? kuppi.getStatus().name() : null);
//
//        // Tutor info
//        if (kuppi.getTutor() != null) {
//            dto.setTutorId(kuppi.getTutor().getId());
//            dto.setTutorFullName(kuppi.getTutor().getFullName());
//            // If you have firstName + lastName instead:
//            // dto.setTutorFullName(kuppi.getTutor().getFirstName() + " " + kuppi.getTutor().getLastName());
//        }
//
//        // Academic info – flattened
//        if (kuppi.getUniversity() != null) {
//            dto.setUniversityName(kuppi.getUniversity().getName());
//        }
//        if (kuppi.getDepartment() != null) {
//            dto.setDepartmentName(kuppi.getDepartment().getName());
//        }
//        if (kuppi.getDegree() != null) {
//            dto.setDegreeName(kuppi.getDegree().getName());
//        }
//        if (kuppi.getSubject() != null) {
//            dto.setSubjectName(kuppi.getSubject().getName());
//        }
//
//        // Contents
//        if (kuppi.getContents() != null) {
//            List<KuppiContentDto> contentDtos = kuppi.getContents().stream()
//                    .map(content -> {
//                        KuppiContentDto cd = new KuppiContentDto();
//                        cd.setId(content.getId());
//                        cd.setTitle(content.getTitle());
//                        cd.setType(content.getType() != null ? content.getType().name() : null);
//                        cd.setUrl(content.getUrl());
//                        cd.setTextDescription(content.getTextDescription());
//                        return cd;
//                    })
//                    .toList();
//            dto.setContents(contentDtos);
//        }
//
//        return dto;
//    }
//
//    // Update the mapToViewDto method in KuppiService.java
//    public KuppiViewDto mapToViewDto(Kuppi kuppi) {
//        KuppiViewDto dto = new KuppiViewDto();
//
//        dto.setId(kuppi.getId());
//        dto.setTitle(kuppi.getTitle());
//        dto.setDescription(kuppi.getDescription());
//        dto.setPrice(kuppi.getPrice());
//        dto.setAcademicYear(kuppi.getAcademicYear());
//        dto.setStatus(kuppi.getStatus() != null ? kuppi.getStatus().name() : null);
//        dto.setImageUrl(kuppi.getImageUrl());  // Add this line
//
//        // Tutor info
//        if (kuppi.getTutor() != null) {
//            dto.setTutorId(kuppi.getTutor().getId());
//            dto.setTutorFullName(kuppi.getTutor().getFullName());
//        }
//
//        // Academic info – flattened
//        if (kuppi.getUniversity() != null) {
//            dto.setUniversityName(kuppi.getUniversity().getName());
//        }
//        if (kuppi.getDepartment() != null) {
//            dto.setDepartmentName(kuppi.getDepartment().getName());
//        }
//        if (kuppi.getDegree() != null) {
//            dto.setDegreeName(kuppi.getDegree().getName());
//        }
//        if (kuppi.getSubject() != null) {
//            dto.setSubjectName(kuppi.getSubject().getName());
//        }
//
//        // Contents
//        if (kuppi.getContents() != null) {
//            List<KuppiContentDto> contentDtos = kuppi.getContents().stream()
//                    .map(content -> {
//                        KuppiContentDto cd = new KuppiContentDto();
//                        cd.setId(content.getId());
//                        cd.setTitle(content.getTitle());
//                        cd.setType(content.getType() != null ? content.getType().name() : null);
//                        cd.setUrl(content.getUrl());
//                        cd.setTextDescription(content.getTextDescription());
//                        return cd;
//                    })
//                    .toList();
//            dto.setContents(contentDtos);
//        }
//
//        // Calculate average rating
//        List<Review> reviews = reviewRepository.findByKuppi(kuppi);
//        if (!reviews.isEmpty()) {
//            double average = reviews.stream()
//                    .mapToInt(Review::getRating)
//                    .average()
//                    .orElse(0.0);
//            dto.setAverageRating(average);
//            dto.setRatingCount(reviews.size());
//        } else {
//            dto.setAverageRating(0.0);
//            dto.setRatingCount(0);
//        }
//
//        return dto;
//    }

    // Update the mapToViewDto method in KuppiService.java
//    public KuppiViewDto mapToViewDto(Kuppi kuppi) {
//        KuppiViewDto dto = new KuppiViewDto();
//
//        dto.setId(kuppi.getId());
//        dto.setTitle(kuppi.getTitle());
//        dto.setDescription(kuppi.getDescription());
//        dto.setPrice(kuppi.getPrice());
//        dto.setAcademicYear(kuppi.getAcademicYear());
//        dto.setStatus(kuppi.getStatus() != null ? kuppi.getStatus().name() : null);
//
//        // IMPORTANT: Make sure imageUrl is included
//        dto.setImageUrl(kuppi.getImageUrl());
//
//        // Tutor info
//        if (kuppi.getTutor() != null) {
//            dto.setTutorId(kuppi.getTutor().getId());
//            dto.setTutorFullName(kuppi.getTutor().getFullName());
//        }
//
//        // Academic info – flattened
//        if (kuppi.getUniversity() != null) {
//            dto.setUniversityName(kuppi.getUniversity().getName());
//        }
//        if (kuppi.getDepartment() != null) {
//            dto.setDepartmentName(kuppi.getDepartment().getName());
//        }
//        if (kuppi.getDegree() != null) {
//            dto.setDegreeName(kuppi.getDegree().getName());
//        }
//        if (kuppi.getSubject() != null) {
//            dto.setSubjectName(kuppi.getSubject().getName());
//        }
//
//        // Contents
//        if (kuppi.getContents() != null) {
//            List<KuppiContentDto> contentDtos = kuppi.getContents().stream()
//                    .map(content -> {
//                        KuppiContentDto cd = new KuppiContentDto();
//                        cd.setId(content.getId());
//                        cd.setTitle(content.getTitle());
//                        cd.setType(content.getType() != null ? content.getType().name() : null);
//                        cd.setUrl(content.getUrl());
//                        cd.setTextDescription(content.getTextDescription());
//                        return cd;
//                    })
//                    .toList();
//            dto.setContents(contentDtos);
//        }
//
//        // Calculate average rating
//        List<Review> reviews = reviewRepository.findByKuppi(kuppi);
//        if (!reviews.isEmpty()) {
//            double average = reviews.stream()
//                    .mapToInt(Review::getRating)
//                    .average()
//                    .orElse(0.0);
//            dto.setAverageRating(average);
//            dto.setRatingCount(reviews.size());
//        } else {
//            dto.setAverageRating(0.0);
//            dto.setRatingCount(0);
//        }
//
//        return dto;
//    }


    // Update the mapToViewDto method in KuppiService.java
    public KuppiViewDto mapToViewDto(Kuppi kuppi) {
        KuppiViewDto dto = new KuppiViewDto();

        dto.setId(kuppi.getId());
        dto.setTitle(kuppi.getTitle());
        dto.setDescription(kuppi.getDescription());
        dto.setPrice(kuppi.getPrice());
        dto.setAcademicYear(kuppi.getAcademicYear());
        dto.setStatus(kuppi.getStatus() != null ? kuppi.getStatus().name() : null);
        dto.setImageUrl(kuppi.getImageUrl());

        // Tutor info
        if (kuppi.getTutor() != null) {
            dto.setTutorId(kuppi.getTutor().getId());
            dto.setTutorFullName(kuppi.getTutor().getFullName());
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
            dto.setSubjectId(kuppi.getSubject().getId());  // Add this line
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



// In KuppiService.java, add these methods after your existing methods

    private void addRatingInfoToDto(KuppiResponseDto dto, Kuppi kuppi) {
        List<Review> reviews = reviewRepository.findByKuppi(kuppi);

        if (!reviews.isEmpty()) {
            // Calculate average rating
            double average = reviews.stream()
                    .mapToInt(Review::getRating)
                    .average()
                    .orElse(0.0);
            dto.setAverageRating(Math.round(average * 10) / 10.0);
            dto.setRatingCount(reviews.size());

            // Generate star rating string
            dto.setRatingStars(generateStarRating(average));

            // Count ratings by star level
            dto.setFiveStarCount((int) reviews.stream().filter(r -> r.getRating() == 5).count());
            dto.setFourStarCount((int) reviews.stream().filter(r -> r.getRating() == 4).count());
            dto.setThreeStarCount((int) reviews.stream().filter(r -> r.getRating() == 3).count());
            dto.setTwoStarCount((int) reviews.stream().filter(r -> r.getRating() == 2).count());
            dto.setOneStarCount((int) reviews.stream().filter(r -> r.getRating() == 1).count());

            // Get recent reviews (last 3)
            dto.setRecentReviews(
                    reviews.stream()
                            .sorted((r1, r2) -> r2.getCreatedAt().compareTo(r1.getCreatedAt()))
                            .limit(3)
                            .map(this::mapToReviewResponseDto)
                            .toList()
            );
        } else {
            dto.setAverageRating(0.0);
            dto.setRatingCount(0);
            dto.setRatingStars("☆☆☆☆☆");
            dto.setFiveStarCount(0);
            dto.setFourStarCount(0);
            dto.setThreeStarCount(0);
            dto.setTwoStarCount(0);
            dto.setOneStarCount(0);
            dto.setRecentReviews(List.of());
        }
    }

    private String generateStarRating(double average) {
        int fullStars = (int) Math.floor(average);
        boolean hasHalfStar = (average - fullStars) >= 0.5;

        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < fullStars; i++) {
            stars.append("★");
        }
        if (hasHalfStar) {
            stars.append("½");
        }
        while (stars.length() < 5) {
            stars.append("☆");
        }
        return stars.toString();
    }

    private ReviewResponseDto mapToReviewResponseDto(Review review) {
        ReviewResponseDto dto = new ReviewResponseDto();
        dto.setId(review.getId());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        dto.setStudentName(review.getStudent().getFullName());
        dto.setCreatedAt(review.getCreatedAt());
        return dto;
    }

}
