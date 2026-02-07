package com.example.demo.repository;

import com.example.demo.entity.Kuppi;
import com.example.demo.entity.KuppiContent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KuppiContentRepository extends JpaRepository<KuppiContent, Long> {
    List<KuppiContent> findByKuppi(Kuppi kuppi);
    void deleteByKuppi(Kuppi kuppi);
}
