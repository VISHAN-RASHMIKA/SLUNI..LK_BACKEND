// AdminKuppiActionResponse.java
package com.example.demo.dto;

public class AdminKuppiActionResponse {

    private String message;
    private KuppiResponseDto kuppi;

    public AdminKuppiActionResponse(String message, KuppiResponseDto kuppi) {
        this.message = message;
        this.kuppi = kuppi;
    }

    public String getMessage() {
        return message;
    }

    public KuppiResponseDto getKuppi() {
        return kuppi;
    }
}