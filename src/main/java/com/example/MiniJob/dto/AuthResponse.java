package com.example.MiniJob.dto;

public record AuthResponse(
        String message,
        String token,
        String tokenType
) {}