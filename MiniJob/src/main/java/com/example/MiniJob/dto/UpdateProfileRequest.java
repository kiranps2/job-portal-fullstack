
package com.example.MiniJob.dto;

public record UpdateProfileRequest(
        String fullName,
        String email,
        String location,
        String skills
) {}
