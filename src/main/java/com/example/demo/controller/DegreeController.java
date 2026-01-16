package com.example.demo.controller;

import com.example.demo.entity.Degree;
import com.example.demo.service.DegreeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/degrees")
public class DegreeController {

    @Autowired
    private DegreeService degreeService;

    @GetMapping("/department/{departmentId}")
    public List<Degree> getDegreesByDepartmentId(@PathVariable Long departmentId) {
        return degreeService.getDegreesByDepartmentId(departmentId);
    }
}