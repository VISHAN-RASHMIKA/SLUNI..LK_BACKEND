//// src/main/java/com/example/demo/controller/PublicController.java
//package com.example.demo.controller;
//
//import com.example.demo.entity.University;
//import com.example.demo.service.UniversityService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/public")
//public class PublicController {
//
//    @Autowired
//    private UniversityService universityService;
//
//    @GetMapping("/universities")
//    public List<University> getAllUniversities() {
//        return universityService.getAllUniversities();
//    }
//}

// src/main/java/com/example/demo/controller/PublicController.java
package com.example.demo.controller;

import com.example.demo.entity.Degree;
import com.example.demo.entity.Department;
import com.example.demo.entity.University;
import com.example.demo.service.DegreeService;
import com.example.demo.service.DepartmentService;
import com.example.demo.service.UniversityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
@CrossOrigin(origins = "*", maxAge = 3600) // Allow all origins for public endpoints
public class PublicController {

    @Autowired
    private UniversityService universityService;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private DegreeService degreeService;

    @GetMapping("/universities")
    public List<University> getAllUniversities() {
        return universityService.getAllUniversities();
    }

    @GetMapping("/departments/university/{universityId}")
    public List<Department> getDepartmentsByUniversity(@PathVariable Long universityId) {
        return departmentService.getDepartmentsByUniversityId(universityId);
    }

    @GetMapping("/degrees/department/{departmentId}")
    public List<Degree> getDegreesByDepartment(@PathVariable Long departmentId) {
        return degreeService.getDegreesByDepartmentId(departmentId);
    }
}