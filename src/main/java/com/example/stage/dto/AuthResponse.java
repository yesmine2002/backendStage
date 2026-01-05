package com.example.stage.dto;

public class AuthResponse {
    private String token;

    // Constructeur par défaut
    public AuthResponse() {}

    // Constructeur avec token
    public AuthResponse(String token) {
        this.token = token;
    }

    // Getter et setter
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}