package com.example.demo.dto;

import lombok.Data;

@Data
public class WithdrawalRequestDto {
    private Long id;
    private Double amount;
    private String bankDetails;
}