//package com.example.demo.service;
//
//
//import com.example.demo.dto.AuthResponse;
//import com.example.demo.dto.LoginRequest;
//import com.example.demo.dto.RegisterRequest;
//import com.example.demo.dto.TutorApplicationRequest;
//import com.example.demo.entity.*;
//import com.example.demo.repository.DegreeRepository;
//import com.example.demo.repository.DepartmentRepository;
//import com.example.demo.repository.UniversityRepository;
//import com.example.demo.repository.UserRepository;
//import com.example.demo.util.JwtUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
////
////@Service
////public class AuthService {
////
////    @Autowired
////    private UserRepository userRepository;
////
////    @Autowired
////    private PasswordEncoder passwordEncoder;
////
////    @Autowired
////    private JwtUtil jwtUtil;
////
////    public AuthResponse register(RegisterRequest request) {
////        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
////            throw new RuntimeException("Email already exists");
////        }
////
////        Student student = new Student();
////        student.setEmail(request.getEmail());
////        student.setPassword(passwordEncoder.encode(request.getPassword()));
////        student.setFullName(request.getFullName());
////        student.setRole(Role.STUDENT);
////
////        userRepository.save(student);
////
////        String token = jwtUtil.generateToken(student.getEmail(), student.getRole().name());
////
////        AuthResponse response = new AuthResponse();
////        response.setToken(token);
////        response.setRole(student.getRole().name());
////        response.setEmail(student.getEmail());
////
////        return response;
////    }
////
////    public AuthResponse login(LoginRequest request) {
////        User user = userRepository.findByEmail(request.getEmail())
////                .orElseThrow(() -> new RuntimeException("User not found"));
////
////        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
////            throw new RuntimeException("Invalid password");
////        }
////
////        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
////
////        AuthResponse response = new AuthResponse();
////        response.setToken(token);
////        response.setRole(user.getRole().name());
////        response.setEmail(user.getEmail());
////
////        return response;
////    }
////}
//
//
//@Service
//public class AuthService {
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private UniversityRepository universityRepository;
//
//    @Autowired
//    private DepartmentRepository departmentRepository;
//
//    @Autowired
//    private DegreeRepository degreeRepository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    public AuthResponse register(RegisterRequest request) {
//        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
//            throw new RuntimeException("Email already exists");
//        }
//
//        User user;
//
//        if (request.getRole() == Role.STUDENT) {
//            Student student = new Student();
//            student.setEmail(request.getEmail());
//            student.setPassword(passwordEncoder.encode(request.getPassword()));
//            student.setFullName(request.getFullName());
//            student.setRole(Role.STUDENT);
//
//            // Set academic profile
//            if (request.getUniversityId() != null) {
//                student.setUniversity(universityRepository.findById(request.getUniversityId())
//                        .orElseThrow(() -> new RuntimeException("University not found")));
//            }
//
//            if (request.getDepartmentId() != null) {
//                student.setDepartment(departmentRepository.findById(request.getDepartmentId())
//                        .orElseThrow(() -> new RuntimeException("Department not found")));
//            }
//
//            if (request.getDegreeId() != null) {
//                student.setDegree(degreeRepository.findById(request.getDegreeId())
//                        .orElseThrow(() -> new RuntimeException("Degree not found")));
//            }
//
//            student.setAcademicYear(request.getAcademicYear());
//
//            user = student;
//        } else if (request.getRole() == Role.TUTOR) {
//            Tutor tutor = new Tutor();
//            tutor.setEmail(request.getEmail());
//            tutor.setPassword(passwordEncoder.encode(request.getPassword()));
//            tutor.setFullName(request.getFullName());
//            tutor.setRole(Role.TUTOR);
//            tutor.setQualifications(request.getQualifications());
//            tutor.setExpertiseSubjects(request.getExpertiseSubjects());
//            tutor.setVerified(false); // Needs admin approval
//
//            // Set academic profile
//            if (request.getUniversityId() != null) {
//                tutor.setUniversity(universityRepository.findById(request.getUniversityId())
//                        .orElseThrow(() -> new RuntimeException("University not found")));
//            }
//
//            if (request.getDepartmentId() != null) {
//                tutor.setDepartment(departmentRepository.findById(request.getDepartmentId())
//                        .orElseThrow(() -> new RuntimeException("Department not found")));
//            }
//
//            if (request.getDegreeId() != null) {
//                tutor.setDegree(degreeRepository.findById(request.getDegreeId())
//                        .orElseThrow(() -> new RuntimeException("Degree not found")));
//            }
//
//            user = tutor;
//        } else if (request.getRole() == Role.ADMIN) {
//            // Admin registration should be more restricted in production
//            Admin admin = new Admin();
//            admin.setEmail(request.getEmail());
//            admin.setPassword(passwordEncoder.encode(request.getPassword()));
//            admin.setFullName(request.getFullName());
//            admin.setRole(Role.ADMIN);
//
//            user = admin;
//        } else {
//            throw new RuntimeException("Invalid role specified");
//        }
//
//        userRepository.save(user);
//
//        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
//
//        AuthResponse response = new AuthResponse();
//        response.setToken(token);
//        response.setRole(user.getRole().name());
//        response.setEmail(user.getEmail());
//
//        return response;
//    }
//
//    public AuthResponse login(LoginRequest request) {
//        User user = userRepository.findByEmail(request.getEmail())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            throw new RuntimeException("Invalid password");
//        }
//
//        if (!user.isActive()) {
//            throw new RuntimeException("Account is deactivated");
//        }
//
//        // Check if tutor is verified
//        if (user.getRole() == Role.TUTOR) {
//            Tutor tutor = (Tutor) user;
//            if (!tutor.isVerified()) {
//                throw new RuntimeException("Tutor account is not verified yet");
//            }
//        }
//
//        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
//
//        AuthResponse response = new AuthResponse();
//        response.setToken(token);
//        response.setRole(user.getRole().name());
//        response.setEmail(user.getEmail());
//
//        return response;
//    }
//
//    public void applyToBecomeTutor(TutorApplicationRequest request) {
//        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
//            throw new RuntimeException("Email already exists");
//        }
//
//        Tutor tutor = new Tutor();
//        tutor.setEmail(request.getEmail());
//        tutor.setPassword(passwordEncoder.encode(request.getPassword()));
//        tutor.setFullName(request.getFullName());
//        tutor.setRole(Role.TUTOR);
//        tutor.setQualifications(request.getQualifications());
//        tutor.setExpertiseSubjects(request.getExpertiseSubjects());
//        tutor.setVerified(false); // Needs admin approval
//
//        // Set academic profile
//        tutor.setUniversity(universityRepository.findById(request.getUniversityId())
//                .orElseThrow(() -> new RuntimeException("University not found")));
//
//        tutor.setDepartment(departmentRepository.findById(request.getDepartmentId())
//                .orElseThrow(() -> new RuntimeException("Department not found")));
//
//        tutor.setDegree(degreeRepository.findById(request.getDegreeId())
//                .orElseThrow(() -> new RuntimeException("Degree not found")));
//
//        userRepository.save(tutor);
//    }
//}

package com.example.demo.service;

import com.example.demo.dto.*;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.*;
import jakarta.persistence.PersistenceContext;
import org.springframework.jdbc.core.JdbcTemplate; // Import JdbcTemplate
import org.springframework.beans.factory.annotation.Autowired; // Import Autowired
import com.example.demo.repository.UniversityRepository;
import com.example.demo.repository.DepartmentRepository;
import com.example.demo.repository.DegreeRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.util.JwtUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//@Service
//public class AuthService {
//
//    @PersistenceContext
//    private EntityManager entityManager;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private UniversityRepository universityRepository;
//
//    @Autowired
//    private DepartmentRepository departmentRepository;
//
//    @Autowired
//    private DegreeRepository degreeRepository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private JdbcTemplate jdbcTemplate; // Autowire JdbcTemplate for native queries
//
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    public AuthResponse register(RegisterRequest request) {
//        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
//            throw new RuntimeException("Email already exists");
//        }
//
//        User user;
//
//        if (request.getRole() == Role.STUDENT) {
//            Student student = new Student();
//            student.setEmail(request.getEmail());
//            student.setPassword(passwordEncoder.encode(request.getPassword()));
//            student.setFullName(request.getFullName());
//            student.setRole(Role.STUDENT);
//
//            // Set academic profile
//            if (request.getUniversityId() != null) {
//                student.setUniversity(universityRepository.findById(request.getUniversityId())
//                        .orElseThrow(() -> new RuntimeException("University not found")));
//            }
//
//            if (request.getDepartmentId() != null) {
//                student.setDepartment(departmentRepository.findById(request.getDepartmentId())
//                        .orElseThrow(() -> new RuntimeException("Department not found")));
//            }
//
//            if (request.getDegreeId() != null) {
//                student.setDegree(degreeRepository.findById(request.getDegreeId())
//                        .orElseThrow(() -> new RuntimeException("Degree not found")));
//            }
//
//            student.setAcademicYear(request.getAcademicYear());
//
//            user = student;
//        } else if (request.getRole() == Role.TUTOR) {
//            Tutor tutor = new Tutor();
//            tutor.setEmail(request.getEmail());
//            tutor.setPassword(passwordEncoder.encode(request.getPassword()));
//            tutor.setFullName(request.getFullName());
//            tutor.setRole(Role.TUTOR);
//            tutor.setQualifications(request.getQualifications());
//            tutor.setExpertiseSubjects(request.getExpertiseSubjects());
//            tutor.setVerified(false); // Needs admin approval
//
//            // Set academic profile
//            if (request.getUniversityId() != null) {
//                tutor.setUniversity(universityRepository.findById(request.getUniversityId())
//                        .orElseThrow(() -> new RuntimeException("University not found")));
//            }
//
//            if (request.getDepartmentId() != null) {
//                tutor.setDepartment(departmentRepository.findById(request.getDepartmentId())
//                        .orElseThrow(() -> new RuntimeException("Department not found")));
//            }
//
//            if (request.getDegreeId() != null) {
//                tutor.setDegree(degreeRepository.findById(request.getDegreeId())
//                        .orElseThrow(() -> new RuntimeException("Degree not found")));
//            }
//
//            user = tutor;
//        } else if (request.getRole() == Role.ADMIN) {
//            // Admin registration should be more restricted in production
//            Admin admin = new Admin();
//            admin.setEmail(request.getEmail());
//            admin.setPassword(passwordEncoder.encode(request.getPassword()));
//            admin.setFullName(request.getFullName());
//            admin.setRole(Role.ADMIN);
//
//            user = admin;
//        } else {
//            throw new RuntimeException("Invalid role specified");
//        }
//
//        userRepository.save(user);
//
//        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
//
//        AuthResponse response = new AuthResponse();
//        response.setToken(token);
//        response.setRole(user.getRole().name());
//        response.setEmail(user.getEmail());
//
//        return response;
//    }
////
////    public AuthResponse login(LoginRequest request) {
////        User user = userRepository.findByEmail(request.getEmail())
////                .orElseThrow(() -> new RuntimeException("User not found"));
////
////        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
////            throw new RuntimeException("Invalid password");
////        }
////
////        if (!user.isActive()) {
////            throw new RuntimeException("Account is deactivated");
////        }
////
////        // Check if tutor is verified
////        if (user.getRole() == Role.TUTOR) {
////            Tutor tutor = (Tutor) user;
////            if (!tutor.isVerified()) {
////                throw new RuntimeException("Tutor account is not verified yet");
////            }
////        }
////
////        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
////
////        AuthResponse response = new AuthResponse();
////        response.setToken(token);
////        response.setRole(user.getRole().name());
////        response.setEmail(user.getEmail());
////
////        return response;
////    }
//
//    public AuthResponse login(LoginRequest request) {
//        User user = userRepository.findByEmail(request.getEmail())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            throw new RuntimeException("Invalid password");
//        }
//
//        if (!user.isActive()) {
//            throw new RuntimeException("Account is deactivated");
//        }
//
//        // Important: check verification only if current role is TUTOR
//        if (user.getRole() == Role.TUTOR) {
//            Tutor tutor = (Tutor) user;
//            if (!tutor.isVerified()) {
//                throw new RuntimeException("Tutor account is not yet verified by admin");
//            }
//        }
//
//        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
//        AuthResponse response = new AuthResponse();
//        response.setToken(token);
//        response.setRole(user.getRole().name());
//        response.setEmail(user.getEmail());
//        return response;
//    }
//    // AuthService.java (add this method)
//    public User getUserFromToken(String token) {
//        String email = jwtUtil.extractUsername(token);
//        return userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//    }
//
//    public void applyToBecomeTutor(TutorApplicationRequest request) {
//        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
//            throw new RuntimeException("Email already exists");
//        }
//
//        Tutor tutor = new Tutor();
//        tutor.setEmail(request.getEmail());
//        tutor.setPassword(passwordEncoder.encode(request.getPassword()));
//        tutor.setFullName(request.getFullName());
//        tutor.setRole(Role.TUTOR);
//        tutor.setQualifications(request.getQualifications());
//        tutor.setExpertiseSubjects(request.getExpertiseSubjects());
//        tutor.setVerified(false); // Needs admin approval
//
//        // Set academic profile
//        tutor.setUniversity(universityRepository.findById(request.getUniversityId())
//                .orElseThrow(() -> new RuntimeException("University not found")));
//
//        tutor.setDepartment(departmentRepository.findById(request.getDepartmentId())
//                .orElseThrow(() -> new RuntimeException("Department not found")));
//
//        tutor.setDegree(degreeRepository.findById(request.getDegreeId())
//                .orElseThrow(() -> new RuntimeException("Degree not found")));
//
//        userRepository.save(tutor);
//    }
//
////    @Transactional
////    public void upgradeStudentToTutor(Long userId, TutorUpgradeRequest request) {
////        User user = userRepository.findById(userId)
////                .orElseThrow(() -> new RuntimeException("User not found"));
////
////        if (user.getRole() != Role.STUDENT) {
////            throw new RuntimeException("Only students can upgrade to tutor");
////        }
////
////        if (user instanceof Tutor) {
////            throw new RuntimeException("User is already a tutor");
////        }
////
////        // Create new Tutor entity with same base data
////        Tutor tutor = new Tutor();
////        tutor.setId(user.getId());           // ← important: same ID
////        tutor.setEmail(user.getEmail());
////        tutor.setPassword(user.getPassword());
////        tutor.setFullName(user.getFullName());
////        tutor.setRole(Role.TUTOR);
////        tutor.setActive(user.isActive());
////        tutor.setCreatedAt(user.getCreatedAt());
////        tutor.setUpdatedAt(LocalDateTime.now());
////
////        // Copy academic info from student
////        if (user instanceof Student) {
////            Student student = (Student) user;
////            tutor.setUniversity(student.getUniversity());
////            tutor.setDepartment(student.getDepartment());
////            tutor.setDegree(student.getDegree());
////            // You can decide whether to keep academicYear or not
////            // tutor.setAcademicYear(student.getAcademicYear()); // optional
////        }
////
////        // Set tutor specific fields
////        tutor.setQualifications(request.getQualifications());
////        tutor.setExpertiseSubjects(request.getExpertiseSubjects());
////        tutor.setVerified(false);
////        tutor.setWalletBalance(0.0);
////
////        // Save the new tutor (same ID)
////        userRepository.save(tutor);
////
////        // Optional: delete old student record if you really want clean separation
////        // But most systems just keep it as tutor now (recommended)
////        // userRepository.delete(user);  // ← only if you want strict separation
////    }
//
////
////    @Transactional
////    public void upgradeStudentToTutor(Long userId, TutorUpgradeRequest request) {
////        // 1. Fetch the student to get the data we need to copy
////        Student student = (Student) userRepository.findById(userId)
////                .orElseThrow(() -> new RuntimeException("Student not found"));
////
////        if (student.getRole() != Role.STUDENT) {
////            throw new RuntimeException("Only students can upgrade to tutor");
////        }
////
////        // 2. Get the IDs from the student's relationships
////        Long universityId = student.getUniversity() != null ? student.getUniversity().getId() : null;
////        Long departmentId = student.getDepartment() != null ? student.getDepartment().getId() : null;
////        Long degreeId = student.getDegree() != null ? student.getDegree().getId() : null;
////
////        // 3. Use JdbcTemplate to execute native SQL queries
////
////        // a) Insert into the tutors table
////        String insertTutorSql = "INSERT INTO tutors (id, qualifications, expertise_subjects, is_verified, wallet_balance, university_id, department_id, degree_id) " +
////                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
////        jdbcTemplate.update(insertTutorSql,
////                userId,
////                request.getQualifications(),
////                request.getExpertiseSubjects(),
////                false, // is_verified
////                0.0,  // wallet_balance
////                universityId,
////                departmentId,
////                degreeId
////        );
////
////        // b) Delete from the students table
////        String deleteStudentSql = "DELETE FROM students WHERE id = ?";
////        jdbcTemplate.update(deleteStudentSql, userId);
////
////        // c) Update the role in the base users table
////        String updateUserRoleSql = "UPDATE users SET role = 'TUTOR' WHERE id = ?";
////        jdbcTemplate.update(updateUserRoleSql, userId);
////
////        // 4. Clear the persistence context to prevent any stale entity issues
////        entityManager.clear();
////    }
//
//
//    @Transactional
//    public void upgradeStudentToTutor(Long userId, TutorUpgradeRequest request) {
//        Student student = (Student) userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//
//        if (student.getRole() != Role.STUDENT) {
//            throw new RuntimeException("Only students can upgrade to tutor");
//        }
//
//        Long universityId   = student.getUniversity()   != null ? student.getUniversity().getId()   : null;
//        Long departmentId   = student.getDepartment()   != null ? student.getDepartment().getId()   : null;
//        Long degreeId       = student.getDegree()       != null ? student.getDegree().getId()       : null;
//        Integer academicYear = student.getAcademicYear();   // ← ADD THIS LINE
//
//        String insertTutorSql =
//                "INSERT INTO tutors (id, qualifications, expertise_subjects, is_verified, wallet_balance, " +
//                        "university_id, department_id, degree_id, academic_year) " +           // ← add academic_year
//                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";                                   // ← add one more ?
//
//        jdbcTemplate.update(insertTutorSql,
//                userId,
//                request.getQualifications(),
//                request.getExpertiseSubjects(),
//                false,
//                0.0,
//                universityId,
//                departmentId,
//                degreeId,
//                academicYear           // ← pass the value here
//        );
//
//        // Delete from students
//        jdbcTemplate.update("DELETE FROM students WHERE id = ?", userId);
//
//        // Update role
//        jdbcTemplate.update("UPDATE users SET role = 'TUTOR' WHERE id = ?", userId);
//
//        entityManager.clear();
//    }
//}

@Service
public class AuthService {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UniversityRepository universityRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private DegreeRepository degreeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CloudinaryService cloudinaryService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user;

        if (request.getRole() == Role.STUDENT) {
            Student student = new Student();
            student.setEmail(request.getEmail());
            student.setPassword(passwordEncoder.encode(request.getPassword()));
            student.setFullName(request.getFullName());
            student.setRole(Role.STUDENT);

            if (request.getUniversityId() != null) {
                student.setUniversity(universityRepository.findById(request.getUniversityId())
                        .orElseThrow(() -> new RuntimeException("University not found")));
            }

            if (request.getDepartmentId() != null) {
                student.setDepartment(departmentRepository.findById(request.getDepartmentId())
                        .orElseThrow(() -> new RuntimeException("Department not found")));
            }

            if (request.getDegreeId() != null) {
                student.setDegree(degreeRepository.findById(request.getDegreeId())
                        .orElseThrow(() -> new RuntimeException("Degree not found")));
            }

            student.setAcademicYear(request.getAcademicYear());
            user = student;
        } else if (request.getRole() == Role.TUTOR) {
            Tutor tutor = new Tutor();
            tutor.setEmail(request.getEmail());
            tutor.setPassword(passwordEncoder.encode(request.getPassword()));
            tutor.setFullName(request.getFullName());
            tutor.setRole(Role.TUTOR);
            tutor.setQualifications(request.getQualifications());
            tutor.setExpertiseSubjects(request.getExpertiseSubjects());
            tutor.setVerified(false);

            if (request.getUniversityId() != null) {
                tutor.setUniversity(universityRepository.findById(request.getUniversityId())
                        .orElseThrow(() -> new RuntimeException("University not found")));
            }

            if (request.getDepartmentId() != null) {
                tutor.setDepartment(departmentRepository.findById(request.getDepartmentId())
                        .orElseThrow(() -> new RuntimeException("Department not found")));
            }

            if (request.getDegreeId() != null) {
                tutor.setDegree(degreeRepository.findById(request.getDegreeId())
                        .orElseThrow(() -> new RuntimeException("Degree not found")));
            }

            user = tutor;
        } else if (request.getRole() == Role.ADMIN) {
            Admin admin = new Admin();
            admin.setEmail(request.getEmail());
            admin.setPassword(passwordEncoder.encode(request.getPassword()));
            admin.setFullName(request.getFullName());
            admin.setRole(Role.ADMIN);
            user = admin;
        } else {
            throw new RuntimeException("Invalid role specified");
        }

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setRole(user.getRole().name());
        response.setEmail(user.getEmail());

        return response;
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        if (!user.isActive()) {
            throw new RuntimeException("Account is deactivated");
        }

        if (user.getRole() == Role.TUTOR) {
            Tutor tutor = (Tutor) user;
            if (!tutor.isVerified()) {
                throw new RuntimeException("Tutor account is not yet verified by admin");
            }
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setRole(user.getRole().name());
        response.setEmail(user.getEmail());

        return response;
    }

    public User getUserFromToken(String token) {
        String email = jwtUtil.extractUsername(token);
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void applyToBecomeTutor(TutorApplicationRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        Tutor tutor = new Tutor();
        tutor.setEmail(request.getEmail());
        tutor.setPassword(passwordEncoder.encode(request.getPassword()));
        tutor.setFullName(request.getFullName());
        tutor.setRole(Role.TUTOR);
        tutor.setQualifications(request.getQualifications());
        tutor.setExpertiseSubjects(request.getExpertiseSubjects());
        tutor.setVerified(false);

        tutor.setUniversity(universityRepository.findById(request.getUniversityId())
                .orElseThrow(() -> new RuntimeException("University not found")));

        tutor.setDepartment(departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found")));

        tutor.setDegree(degreeRepository.findById(request.getDegreeId())
                .orElseThrow(() -> new RuntimeException("Degree not found")));

        userRepository.save(tutor);
    }

    @Transactional
    public void upgradeStudentToTutor(Long userId, TutorUpgradeRequest request) throws IOException {
        Student student = (Student) userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (student.getRole() != Role.STUDENT) {
            throw new RuntimeException("Only students can upgrade to tutor");
        }

        Long universityId = student.getUniversity() != null ? student.getUniversity().getId() : null;
        Long departmentId = student.getDepartment() != null ? student.getDepartment().getId() : null;
        Long degreeId = student.getDegree() != null ? student.getDegree().getId() : null;
        Integer academicYear = student.getAcademicYear();

        // Upload certificates to Cloudinary
        List<String> certificateUrls = new ArrayList<>();

        if (request.getCertificates() != null && !request.getCertificates().isEmpty()) {
            // Limit to 5 certificates
            int count = 0;
            for (MultipartFile certificate : request.getCertificates()) {
                if (count >= 5) break;

                if (certificate != null && !certificate.isEmpty()) {
                    String fileUrl = cloudinaryService.uploadImage(
                            certificate,
                            "tutor-certificates/" + userId
                    );
                    certificateUrls.add(fileUrl);
                    count++;
                }
            }
        }

        // Convert certificate URLs to JSON string
        String certificateUrlsJson = objectMapper.writeValueAsString(certificateUrls);

        // Insert into tutors table
        String insertTutorSql = "INSERT INTO tutors (id, qualifications, expertise_subjects, is_verified, wallet_balance, " +
                "university_id, department_id, degree_id, academic_year, certificate_urls) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(insertTutorSql,
                userId,
                request.getQualifications(),
                request.getExpertiseSubjects(),
                false,
                0.0,
                universityId,
                departmentId,
                degreeId,
                academicYear,
                certificateUrlsJson
        );

        // Delete from students
        jdbcTemplate.update("DELETE FROM students WHERE id = ?", userId);

        // Update role
        jdbcTemplate.update("UPDATE users SET role = 'TUTOR' WHERE id = ?", userId);

        entityManager.clear();
    }
}