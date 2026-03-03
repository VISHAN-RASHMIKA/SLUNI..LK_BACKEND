// src/main/java/com/example/demo/dto/PaymentRequestDto.java
package com.example.demo.dto;

public class PaymentRequestDto {
    private Long kuppiId;
    private String cardNumber;
    private String expiryDate;
    private String cvv;
    private String cardholderName;

    // Getters and setters
    public Long getKuppiId() {
        return kuppiId;
    }

    public void setKuppiId(Long kuppiId) {
        this.kuppiId = kuppiId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    public String getCardholderName() {
        return cardholderName;
    }

    public void setCardholderName(String cardholderName) {
        this.cardholderName = cardholderName;
    }
}