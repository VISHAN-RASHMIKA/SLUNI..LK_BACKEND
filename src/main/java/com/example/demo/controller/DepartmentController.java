package com.example.demo.controller;

import com.example.demo.entity.Department;
import com.example.demo.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/university/{universityId}")
    public List<Department> getDepartmentsByUniversityId(@PathVariable Long universityId) {
        return departmentService.getDepartmentsByUniversityId(universityId);
    }
}