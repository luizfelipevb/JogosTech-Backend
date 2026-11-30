package com.example.jogostech.dto.auth;

public record TokenResponse(
        String token,
        String tipo
) {
}