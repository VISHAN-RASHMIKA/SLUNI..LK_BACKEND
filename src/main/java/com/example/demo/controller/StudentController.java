//////package com.example.demo.controller;
//////
//////import com.example.demo.dto.KuppiViewDto;
//////import com.example.demo.entity.Student;
//////import com.example.demo.entity.University;
//////import com.example.demo.entity.User;
//////import com.example.demo.service.AuthService;
//////import com.example.demo.service.KuppiService;
//////import com.example.demo.service.UniversityService;
//////import jakarta.servlet.http.HttpServletRequest;
//////import org.springframework.beans.factory.annotation.Autowired;
//////import org.springframework.http.ResponseEntity;
//////import org.springframework.security.access.prepost.PreAuthorize;
//////import org.springframework.web.bind.annotation.*;
//////
//////import java.util.List;
//////import java.util.Map;
//////
//////@RestController
//////@RequestMapping("/api/student")
//////@PreAuthorize("hasRole('STUDENT')")
//////public class StudentController {
//////
//////    @Autowired
//////    private KuppiService kuppiService;
//////
//////    @Autowired
//////    private AuthService authService;
//////
//////    @Autowired
//////    private UniversityService universityService;
//////
////////    @GetMapping("/dashboard")
////////    public ResponseEntity<Map<String, Object>> getStudentDashboard(HttpServletRequest request) {
////////        // Get the current user (student)
////////        String token = request.getHeader("Authorization").substring(7);
////////        User currentUser = authService.getUserFromToken(token);
////////
////////        Map<String, Object> dashboardData = Map.of(
////////                "studentName", currentUser.getFullName(),
////////                "university", currentUser.getUniversity(),
////////                "department", currentUser.getDepartment(),
////////                "degree", currentUser.getDegree(),
////////                "academicYear", currentUser.getAcademicYear()
////////        );
////////
////////        return ResponseEntity.ok(dashboardData);
////////    }
//////
//////    @GetMapping("/dashboard")
//////    public ResponseEntity<Map<String, Object>> getStudentDashboard(HttpServletRequest request) {
//////
//////        String token = request.getHeader("Authorization").substring(7);
//////        User currentUser = authService.getUserFromToken(token);
//////
//////        // ✅ CAST User → Student
//////        Student student = (Student) currentUser;
//////
//////        Map<String, Object> dashboardData = Map.of(
//////                "studentName", student.getFullName(),
//////                "university", student.getUniversity().getName(),
//////                "department", student.getDepartment().getName(),
//////                "degree", student.getDegree().getName(),
//////                "academicYear", student.getAcademicYear()
//////        );
//////
//////        return ResponseEntity.ok(dashboardData);
//////    }
//////
//////
////////    @GetMapping("/my-university-kuppis")
////////    public ResponseEntity<List<KuppiViewDto>> getMyUniversityKuppis(HttpServletRequest request) {
////////        // Get the current user (student)
////////        String token = request.getHeader("Authorization").substring(7);
////////        User currentUser = authService.getUserFromToken(token);
////////
////////        // Get kuppis from student's university and academic year
////////        List<KuppiViewDto> kuppis = kuppiService.getKuppisByUniversityAndYear(
////////                currentUser.getUniversity().getId(),
////////                currentUser.getAcademicYear()
////////        );
////////
////////        return ResponseEntity.ok(kuppis);
////////    }
//////
//////
//////    @GetMapping("/my-university-kuppis")
//////    public ResponseEntity<List<KuppiViewDto>> getMyUniversityKuppis(HttpServletRequest request) {
//////
//////        String token = request.getHeader("Authorization").substring(7);
//////        User currentUser = authService.getUserFromToken(token);
//////
//////        // ✅ CAST User → Student
//////        Student student = (Student) currentUser;
//////
//////        List<KuppiViewDto> kuppis = kuppiService.getKuppisByUniversityAndYear(
//////                student.getUniversity().getId(),
//////                student.getAcademicYear()
//////        );
//////
//////        return ResponseEntity.ok(kuppis);
//////    }
//////
//////
//////    @GetMapping("/all-universities")
//////    public ResponseEntity<List<University>> getAllUniversities() {
//////        List<University> universities = universityService.getAllUniversities();
//////        return ResponseEntity.ok(universities);
//////    }
//////
//////    @GetMapping("/explore-kuppis")
//////    public ResponseEntity<List<KuppiViewDto>> exploreKuppis(
//////            @RequestParam(required = false) Long universityId,
//////            @RequestParam(required = false) Long departmentId,
//////            @RequestParam(required = false) Long degreeId,
//////            @RequestParam(required = false) Integer academicYear,
//////            @RequestParam(required = false) Long subjectId) {
//////
//////        List<KuppiViewDto> kuppis = kuppiService.getKuppisByFilters(
//////                universityId,
//////                degreeId,
//////                academicYear,
//////                subjectId
//////        );
//////
//////        return ResponseEntity.ok(kuppis);
//////    }
//////}
////
////package com.example.demo.controller;
////
////import com.example.demo.dto.KuppiViewDto;
////import com.example.demo.entity.Degree;
////import com.example.demo.entity.Department;
////import com.example.demo.entity.University;
////import com.example.demo.entity.Subject;
////
////import com.example.demo.entity.User;
////import com.example.demo.service.AuthService;
////import com.example.demo.service.KuppiService;
////import com.example.demo.service.UniversityService;
////import com.example.demo.service.DepartmentService;
////import com.example.demo.service.DegreeService;
////import com.example.demo.service.SubjectService;
////import jakarta.servlet.http.HttpServletRequest;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.ResponseEntity;
////import org.springframework.security.access.prepost.PreAuthorize;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.List;
////import java.util.Map;
////
////@RestController
////@RequestMapping("/api/student")
////@PreAuthorize("hasRole('STUDENT')")
////public class StudentController {
////
////    @Autowired
////    private KuppiService kuppiService;
////
////    @Autowired
////    private AuthService authService;
////
////    @Autowired
////    private UniversityService universityService;
////
////    @Autowired
////    private DepartmentService departmentService;
////
////    @Autowired
////    private DegreeService degreeService;
////
////    @Autowired
////    private SubjectService subjectService;
////
////    @GetMapping("/dashboard")
////    public ResponseEntity<Map<String, Object>> getStudentDashboard(HttpServletRequest request) {
////        // Get the current user (student)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        Map<String, Object> dashboardData = Map.of(
////                "studentName", currentUser.getFullName(),
////                "university", currentUser.getUniversity(),
////                "department", currentUser.getDepartment(),
////                "degree", currentUser.getDegree(),
////                "academicYear", currentUser.getAcademicYear()
////        );
////
////        return ResponseEntity.ok(dashboardData);
////    }
////
////    @GetMapping("/my-university-subjects")
////    public ResponseEntity<List<Subject>> getMyUniversitySubjects(HttpServletRequest request) {
////        // Get the current user (student)
////        String token = request.getHeader("Authorization").substring(7);
////        User currentUser = authService.getUserFromToken(token);
////
////        // Get subjects from student's university and academic year
////        List<Subject> subjects = subjectService.getSubjectsByDegreeAndYear(
////                currentUser.getDegree().getId(),
////                currentUser.getAcademicYear()
////        );
////
////        return ResponseEntity.ok(subjects);
////    }
////
////    @GetMapping("/my-university-kuppis")
////    public ResponseEntity<List<KuppiViewDto>> getMyUniversityKuppis(@RequestParam Long subjectId) {
////        // Get kuppis by subject
////        List<KuppiViewDto> kuppis = kuppiService.getKuppisBySubject(subjectId);
////
////        return ResponseEntity.ok(kuppis);
////    }
////
////    @GetMapping("/all-universities")
////    public ResponseEntity<List<University>> getAllUniversities() {
////        List<University> universities = universityService.getAllUniversities();
////        return ResponseEntity.ok(universities);
////    }
////
////    @GetMapping("/departments/{universityId}")
////    public ResponseEntity<List<Department>> getDepartmentsByUniversity(@PathVariable Long universityId) {
////        List<Department> departments = departmentService.getDepartmentsByUniversityId(universityId);
////        return ResponseEntity.ok(departments);
////    }
////
////    @GetMapping("/degrees/{departmentId}")
////    public ResponseEntity<List<Degree>> getDegreesByDepartment(@PathVariable Long departmentId) {
////        List<Degree> degrees = degreeService.getDegreesByDepartmentId(departmentId);
////        return ResponseEntity.ok(degrees);
////    }
////
////    @GetMapping("/subjects/{degreeId}/{academicYear}")
////    public ResponseEntity<List<Subject>> getSubjectsByDegreeAndYear(
////            @PathVariable Long degreeId,
////            @PathVariable Integer academicYear) {
////        List<Subject> subjects = subjectService.getSubjectsByDegreeAndYear(degreeId, academicYear);
////        return ResponseEntity.ok(subjects);
////    }
////
////    @GetMapping("/explore-kuppis")
////    public ResponseEntity<List<KuppiViewDto>> getKuppisBySubject(@RequestParam Long subjectId) {
////        List<KuppiViewDto> kuppis = kuppiService.getKuppisBySubject(subjectId);
////        return ResponseEntity.ok(kuppis);
////    }
////}
//
//package com.example.demo.controller;
//
//import com.example.demo.dto.KuppiViewDto;
//import com.example.demo.entity.Degree;
//import com.example.demo.entity.Department;
//import com.example.demo.entity.Student;
//import com.example.demo.entity.University;
//import com.example.demo.entity.Subject;
//import com.example.demo.entity.User;
//import com.example.demo.service.AuthService;
//import com.example.demo.service.KuppiService;
//import com.example.demo.service.UniversityService;
//import com.example.demo.service.DepartmentService;
//import com.example.demo.service.DegreeService;
//import com.example.demo.service.SubjectService;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/student")
//@PreAuthorize("hasRole('STUDENT')")
//public class StudentController {
//
//    @Autowired
//    private KuppiService kuppiService;
//
//    @Autowired
//    private AuthService authService;
//
//    @Autowired
//    private UniversityService universityService;
//
//    @Autowired
//    private DepartmentService departmentService;
//
//    @Autowired
//    private DegreeService degreeService;
//
//    @Autowired
//    private SubjectService subjectService;
//
//    @GetMapping("/dashboard")
//    public ResponseEntity<Map<String, Object>> getStudentDashboard(HttpServletRequest request) {
//        // Get the current user (student)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Cast to Student to access student-specific properties
//        Student student = (Student) currentUser;
//
//        Map<String, Object> dashboardData = Map.of(
//                "studentName", student.getFullName(),
//                "university", student.getUniversity(),
//                "department", student.getDepartment(),
//                "degree", student.getDegree(),
//                "academicYear", student.getAcademicYear()
//        );
//
//        return ResponseEntity.ok(dashboardData);
//    }
//
//    @GetMapping("/my-university-subjects")
//    public ResponseEntity<List<Subject>> getMyUniversitySubjects(HttpServletRequest request) {
//        // Get the current user (student)
//        String token = request.getHeader("Authorization").substring(7);
//        User currentUser = authService.getUserFromToken(token);
//
//        // Cast to Student to access student-specific properties
//        Student student = (Student) currentUser;
//
//        // Get subjects from student's university and academic year
//        List<Subject> subjects = subjectService.getSubjectsByDegreeAndYear(
//                student.getDegree().getId(),
//                student.getAcademicYear()
//        );
//
//        return ResponseEntity.ok(subjects);
//    }
//
//    @GetMapping("/my-university-kuppis")
//    public ResponseEntity<List<KuppiViewDto>> getMyUniversityKuppis(@RequestParam Long subjectId) {
//        // Get kuppis by subject and convert to DTO
//        List<KuppiViewDto> kuppis = kuppiService.getKuppisBySubject(subjectId)
//                .stream()
//                .map(kuppiService::mapToViewDto)
//                .toList();
//
//        return ResponseEntity.ok(kuppis);
//    }
//
//    @GetMapping("/all-universities")
//    public ResponseEntity<List<University>> getAllUniversities() {
//        List<University> universities = universityService.getAllUniversities();
//        return ResponseEntity.ok(universities);
//    }
//
//    @GetMapping("/departments/{universityId}")
//    public ResponseEntity<List<Department>> getDepartmentsByUniversity(@PathVariable Long universityId) {
//        List<Department> departments = departmentService.getDepartmentsByUniversityId(universityId);
//        return ResponseEntity.ok(departments);
//    }
//
//    @GetMapping("/degrees/{departmentId}")
//    public ResponseEntity<List<Degree>> getDegreesByDepartment(@PathVariable Long departmentId) {
//        List<Degree> degrees = degreeService.getDegreesByDepartmentId(departmentId);
//        return ResponseEntity.ok(degrees);
//    }
//
//    @GetMapping("/subjects/{degreeId}/{academicYear}")
//    public ResponseEntity<List<Subject>> getSubjectsByDegreeAndYear(
//            @PathVariable Long degreeId,
//            @PathVariable Integer academicYear) {
//        List<Subject> subjects = subjectService.getSubjectsByDegreeAndYear(degreeId, academicYear);
//        return ResponseEntity.ok(subjects);
//    }
//
//    @GetMapping("/explore-kuppis")
//    public ResponseEntity<List<KuppiViewDto>> getKuppisBySubject(@RequestParam Long subjectId) {
//        // Get kuppis by subject and convert to DTO
//        List<KuppiViewDto> kuppis = kuppiService.getKuppisBySubject(subjectId)
//                .stream()
//                .map(kuppiService::mapToViewDto)
//                .toList();
//
//        return ResponseEntity.ok(kuppis);
//    }
//}

package com.example.demo.controller;

import com.example.demo.dto.KuppiViewDto;
import com.example.demo.dto.RecommendationResponse;
import com.example.demo.dto.StudentProfileDto;
import com.example.demo.entity.*;
import com.example.demo.service.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/student")
@PreAuthorize("hasRole('STUDENT')")
public class StudentController {

    // Add this autowired service
    @Autowired
    private RecommendationService recommendationService;

    @Autowired
    private KuppiService kuppiService;

    @Autowired
    private AuthService authService;

    @Autowired
    private EnrollmentService enrollmentService;


    @Autowired
    private QuestionService questionService;


    @Autowired
    private ReviewService reviewService;


    @Autowired
    private UniversityService universityService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private DegreeService degreeService;

    @Autowired
    private SubjectService subjectService;

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getStudentDashboard(HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Cast to Student to access student-specific properties
        Student student = (Student) currentUser;

        Map<String, Object> dashboardData = Map.of(
                "studentName", student.getFullName(),
                "university", student.getUniversity(),
                "department", student.getDepartment(),
                "degree", student.getDegree(),
                "academicYear", student.getAcademicYear()
        );

        return ResponseEntity.ok(dashboardData);
    }

    @GetMapping("/my-university-subjects")
    public ResponseEntity<List<Subject>> getMyUniversitySubjects(HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Cast to Student to access student-specific properties
        Student student = (Student) currentUser;

        // Get subjects from student's university and academic year
        List<Subject> subjects = subjectService.getSubjectsByDegreeAndYear(
                student.getDegree().getId(),
                student.getAcademicYear()
        );

        return ResponseEntity.ok(subjects);
    }

    @GetMapping("/my-university-kuppis")
    public ResponseEntity<List<KuppiViewDto>> getMyUniversityKuppis(@RequestParam Long subjectId) {
        // Get kuppis by subject and convert to DTO
        List<KuppiViewDto> kuppis = kuppiService.getKuppisBySubject(subjectId)
                .stream()
                .map(kuppiService::mapToViewDto)
                .toList();

        return ResponseEntity.ok(kuppis);
    }

    @GetMapping("/all-universities")
    public ResponseEntity<List<University>> getAllUniversities() {
        List<University> universities = universityService.getAllUniversities();
        return ResponseEntity.ok(universities);
    }

    @GetMapping("/departments/{universityId}")
    public ResponseEntity<List<Department>> getDepartmentsByUniversity(@PathVariable Long universityId) {
        List<Department> departments = departmentService.getDepartmentsByUniversityId(universityId);
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/degrees/{departmentId}")
    public ResponseEntity<List<Degree>> getDegreesByDepartment(@PathVariable Long departmentId) {
        List<Degree> degrees = degreeService.getDegreesByDepartmentId(departmentId);
        return ResponseEntity.ok(degrees);
    }

    @GetMapping("/subjects/{degreeId}/{academicYear}")
    public ResponseEntity<List<Subject>> getSubjectsByDegreeAndYear(
            @PathVariable Long degreeId,
            @PathVariable Integer academicYear) {
        List<Subject> subjects = subjectService.getSubjectsByDegreeAndYear(degreeId, academicYear);
        return ResponseEntity.ok(subjects);
    }

    @GetMapping("/explore-kuppis")
    public ResponseEntity<List<KuppiViewDto>> getKuppisBySubject(@RequestParam Long subjectId) {
        // Get kuppis by subject and convert to DTO
        List<KuppiViewDto> kuppis = kuppiService.getKuppisBySubject(subjectId)
                .stream()
                .map(kuppiService::mapToViewDto)
                .toList();

        return ResponseEntity.ok(kuppis);
    }

    // Add endpoints to get entity details by ID for students
    @GetMapping("/university/{universityId}")
    public ResponseEntity<University> getUniversityById(@PathVariable Long universityId) {
        University university = universityService.getUniversityById(universityId);
        return ResponseEntity.ok(university);
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long departmentId) {
        Department department = departmentService.getDepartmentById(departmentId);
        return ResponseEntity.ok(department);
    }

    @GetMapping("/degree/{degreeId}")
    public ResponseEntity<Degree> getDegreeById(@PathVariable Long degreeId) {
        Degree degree = degreeService.getDegreeById(degreeId);
        return ResponseEntity.ok(degree);
    }

    @GetMapping("/subject/{subjectId}")
    public ResponseEntity<Subject> getSubjectById(@PathVariable Long subjectId) {
        Subject subject = subjectService.getSubjectById(subjectId);
        return ResponseEntity.ok(subject);
    }

    // Add this method to StudentController.java
    @GetMapping("/purchased-kuppis")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<List<KuppiViewDto>> getPurchasedKuppis(HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Get enrollments for this student
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(currentUser.getId());

        // Extract kuppis from enrollments
        List<KuppiViewDto> purchasedKuppis = enrollments.stream()
                .map(enrollment -> {
                    Kuppi kuppi = enrollment.getKuppi();
                    return kuppiService.mapToViewDto(kuppi);
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(purchasedKuppis);
    }


    //
    @GetMapping("/profile")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<StudentProfileDto> getStudentProfile(HttpServletRequest request) {
        // Get the current user (student)
        String token = request.getHeader("Authorization").substring(7);
        User currentUser = authService.getUserFromToken(token);

        // Cast to Student to access student-specific properties
        Student student = (Student) currentUser;

        // Get additional stats
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(student.getId());
        List<Question> questions = questionService.getQuestionsByStudent(student.getId());
        List<Review> reviews = reviewService.getReviewsByStudent(student.getId());

        StudentProfileDto profile = new StudentProfileDto();
        profile.setId(student.getId());
        profile.setFullName(student.getFullName());
        profile.setEmail(student.getEmail());
        profile.setUniversity(student.getUniversity() != null ? student.getUniversity().getName() : "Not set");
        profile.setDepartment(student.getDepartment() != null ? student.getDepartment().getName() : "Not set");
        profile.setDegree(student.getDegree() != null ? student.getDegree().getName() : "Not set");
        profile.setAcademicYear(student.getAcademicYear());
        profile.setJoinedDate(student.getCreatedAt());
        profile.setTotalPurchasedKuppis(enrollments.size());
        profile.setTotalQuestionsAsked(questions.size());
        profile.setTotalReviewsGiven(reviews.size());

        return ResponseEntity.ok(profile);
    }


    // Add this new endpoint
    @GetMapping("/dashboard/recommendations")
    public ResponseEntity<RecommendationResponse> getRecommendations(
            @RequestHeader("Authorization") String token,
            @RequestParam(defaultValue = "5") int topN) {

        try {
            // Extract user from token
            User user = authService.getUserFromToken(token.substring(7));

            // Check if user is a student
            if (user.getRole() != Role.STUDENT) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            // Get recommendations
            RecommendationResponse recommendations = recommendationService.getRecommendations(user.getId(), topN);

            return ResponseEntity.ok(recommendations);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


}
