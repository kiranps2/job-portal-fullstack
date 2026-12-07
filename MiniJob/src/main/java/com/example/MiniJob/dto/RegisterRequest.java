package com.example.MiniJob.dto;

public record RegisterRequest(
        String fullName,
        String email,
        String password,
        String location,
        String skills
) {}