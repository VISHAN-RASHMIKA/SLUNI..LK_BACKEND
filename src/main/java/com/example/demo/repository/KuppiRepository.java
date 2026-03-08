package com.example.demo.repository;

import com.example.demo.entity.User;
import com.example.demo.entity.Kuppi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KuppiRepository extends JpaRepository<Kuppi, Long> {
    List<Kuppi> findByTutor(User tutor);

    List<Kuppi> findByStatus(Kuppi.KuppiStatus status);

    @Query("SELECT k FROM Kuppi k WHERE k.status = :status AND k.university.id = :universityId AND k.degree.id = :degreeId AND k.academicYear = :academicYear")
    List<Kuppi> findApprovedKuppisByFilters(@Param("status") Kuppi.KuppiStatus status,
                                            @Param("universityId") Long universityId,
                                            @Param("degreeId") Long degreeId,
                                            @Param("academicYear") Integer academicYear);

    @Query("SELECT k FROM Kuppi k WHERE k.subject.id = :subjectId AND k.status = :status")
    List<Kuppi> findApprovedKuppisBySubject(@Param("subjectId") Long subjectId,
                                            @Param("status") Kuppi.KuppiStatus status);


    // Add these methods to your existing KuppiRepository interface

    @Query("SELECT k FROM Kuppi k WHERE k.status = :status AND k.university.id = :universityId AND k.academicYear = :academicYear")
    List<Kuppi> findApprovedKuppisByUniversityAndYear(
            @Param("status") Kuppi.KuppiStatus status,
            @Param("universityId") Long universityId,
            @Param("academicYear") Integer academicYear
    );

    @Query("SELECT k FROM Kuppi k WHERE k.status = :status AND k.university.id = :universityId")
    List<Kuppi> findApprovedKuppisByUniversity(
            @Param("status") Kuppi.KuppiStatus status,
            @Param("universityId") Long universityId
    );

}

