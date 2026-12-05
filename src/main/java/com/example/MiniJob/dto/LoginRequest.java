package com.example.MiniJob.dto;

public record LoginRequest(
        String email,
        String password
) {}