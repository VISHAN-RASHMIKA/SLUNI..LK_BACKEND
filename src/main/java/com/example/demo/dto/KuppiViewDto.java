package com.example.demo.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
//@Data
//public class KuppiViewDto {
//    private Long id;
//    private String title;
//    private String description;
//    private BigDecimal price;
//    private Integer academicYear;
//    private String status;
//    private String tutorFullName;
//    private String universityName;
//    private String departmentName;
//    private String degreeName;
//    private String subjectName;
//    private List<KuppiContentDto> contents;
//    // getters & setters

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class KuppiViewDto {
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private Integer academicYear;
    private String status;

    private Long tutorId;
    private String tutorFullName;

    private String universityName;
    private String departmentName;
    private String degreeName;
    private String subjectName;

    private List<KuppiContentDto> contents;

}