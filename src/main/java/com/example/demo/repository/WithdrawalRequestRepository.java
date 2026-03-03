package com.example.demo.repository;

import com.example.demo.entity.User;
import com.example.demo.entity.WithdrawalRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WithdrawalRequestRepository extends JpaRepository<WithdrawalRequest, Long> {
    List<WithdrawalRequest> findByTutor(User tutor);

    List<WithdrawalRequest> findByStatus(WithdrawalRequest.WithdrawalStatus status);
}
