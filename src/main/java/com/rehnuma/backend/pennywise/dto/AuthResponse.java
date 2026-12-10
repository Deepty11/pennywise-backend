package com.rehnuma.backend.pennywise.dto;

public record AuthResponse(
        String accessToken,
        String refreshToken,
        String role
) {}
