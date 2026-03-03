//////package com.example.demo.entity;
//////
//////import jakarta.persistence.*;
//////import lombok.AllArgsConstructor;
//////import lombok.Data;
//////import lombok.EqualsAndHashCode;
//////import lombok.NoArgsConstructor;
//////
////////@Entity
////////@Table(name = "tutors")
////////@Data
////////@NoArgsConstructor
////////@AllArgsConstructor
////////public class Tutor extends User {
////////
////////    @Column(columnDefinition = "TEXT")
////////    private String qualifications; // e.g., "BSc in Computer Science, UoC"
////////
////////    @Column
////////    private String expertiseSubjects; // comma separated or JSON
////////
////////    private boolean isVerified = false;
////////
////////    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
////////    private Double walletBalance = 0.0;
////////}
////////
////////
////////@Entity
////////@Table(name = "tutors")
////////@Data
////////@EqualsAndHashCode(callSuper = true)
////////public class Tutor extends User {
////////
////////    @Column(columnDefinition = "TEXT")
////////    private String qualifications;
////////
////////    @Column
////////    private String expertiseSubjects;
////////
////////    private boolean isVerified = false;
////////
////////    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
////////    private Double walletBalance = 0.0;
////////}
//////
//////@Entity
//////@Table(name = "tutors")
//////@Data
//////@EqualsAndHashCode(callSuper = true)
//////public class Tutor extends User {
//////    @Column(columnDefinition = "TEXT")
//////    private String qualifications;
//////
//////    @Column
//////    private String expertiseSubjects;
//////
//////    private boolean isVerified = false;
//////
//////    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
//////    private Double walletBalance = 0.0;
//////
//////    @ManyToOne
//////    @JoinColumn(name = "university_id")
//////    private University university;
//////
//////    @ManyToOne
//////    @JoinColumn(name = "department_id")
//////    private Department department;
//////
//////    @ManyToOne
//////    @JoinColumn(name = "degree_id")
//////    private Degree degree;
//////}
////
////// src/main/java/com/example/demo/entity/Tutor.java
////package com.example.demo.entity;
////
////import jakarta.persistence.*;
////import lombok.Data;
////import lombok.EqualsAndHashCode;
////
////@Entity
////@Table(name = "tutors")
////@Data
////@EqualsAndHashCode(callSuper = true)
////public class Tutor extends User {
////    @ManyToOne
////    @JoinColumn(name = "university_id")
////    private University university;
////
////    @ManyToOne
////    @JoinColumn(name = "department_id")
////    private Department department;
////
////    @ManyToOne
////    @JoinColumn(name = "degree_id")
////    private Degree degree;
////}
////
////// src/main/java/com/example/demo/entity/Tutor.java
////package com.example.demo.entity;
////
////import jakarta.persistence.*;
////import lombok.Data;
////import lombok.EqualsAndHashCode;
////
////@Entity
////@Table(name = "tutors")
////@Data
////@EqualsAndHashCode(callSuper = true)
////public class Tutor extends User {
////    @Column(columnDefinition = "TEXT")
////    private String qualifications;
////
////    @Column
////    private String expertiseSubjects;
////
////    private boolean isVerified = false;
////
////    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
////    private Double walletBalance = 0.0;
////
////    @ManyToOne
////    @JoinColumn(name = "university_id")
////    private University university;
////
////    @ManyToOne
////    @JoinColumn(name = "department_id")
////    private Department department;
////
////    @ManyToOne
////    @JoinColumn(name = "degree_id")
////    private Degree degree;
////}
//
//// src/main/java/com/example/demo/entity/Tutor.java
//package com.example.demo.entity;
//
//import jakarta.persistence.*;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
//
//import java.math.BigDecimal;
//
//@Entity
//@Table(name = "tutors")
//@Data
//@EqualsAndHashCode(callSuper = true)
//public class Tutor extends User {
//    @Column(columnDefinition = "TEXT")
//    private String qualifications;
//
//    @Column
//    private String expertiseSubjects;
//
//    private boolean isVerified = false;
//
////    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
////    private Double walletBalance = 0.0;
//
//    // In Tutor.java (or wherever walletBalance is defined)
//    @Column(name = "wallet_balance", precision = 12, scale = 2)
//    private BigDecimal walletBalance = BigDecimal.ZERO;
//
//    @ManyToOne
//    @JoinColumn(name = "university_id")
//    private University university;
//
//    @ManyToOne
//    @JoinColumn(name = "department_id")
//    private Department department;
//
//    @ManyToOne
//    @JoinColumn(name = "degree_id")
//    private Degree degree;
//
//    @Column(name = "academic_year")
//    private Integer academicYear;
//
//    // Getter for academicYear
//    public Integer getAcademicYear() {
//        return academicYear;
//    }
//
//    // Setter for academicYear
//    public void setAcademicYear(Integer academicYear) {
//        this.academicYear = academicYear;
//    }
//}

package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

@Entity
@Table(name = "tutors")
@Data
@EqualsAndHashCode(callSuper = true)
public class Tutor extends User {

    @Column(columnDefinition = "TEXT")
    private String qualifications;

    @Column
    private String expertiseSubjects;

    private boolean isVerified = false;

    @Column(name = "wallet_balance", precision = 12, scale = 2)
    private BigDecimal walletBalance = BigDecimal.ZERO;

    @ManyToOne
    @JoinColumn(name = "university_id")
    private University university;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "degree_id")
    private Degree degree;

    @Column(name = "academic_year")
    private Integer academicYear;

    // Store certificate URLs as JSON array or comma-separated string
    @Column(name = "certificate_urls", columnDefinition = "TEXT")
    private String certificateUrls; // Will store JSON array of image URLs

    // Helper method to get certificate URLs
    public String getCertificateUrls() {
        return certificateUrls;
    }

    public void setCertificateUrls(String certificateUrls) {
        this.certificateUrls = certificateUrls;
    }
}