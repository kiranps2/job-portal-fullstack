package com.example.MiniJob.controller;

import com.example.MiniJob.dto.RegisterRequest;
import com.example.MiniJob.dto.LoginRequest;
import com.example.MiniJob.dto.AuthResponse;

import com.example.MiniJob.model.PortalUser;

import com.example.MiniJob.repository.PortalUserRepository;
import com.example.MiniJob.security.JwtService;
import com.example.MiniJob.service.AuthService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final PortalUserRepository userRepository;
    private final JwtService jwtService;

    public AuthController(
            AuthService authService,
            PortalUserRepository userRepository,
            JwtService jwtService) {

        this.authService = authService;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<PortalUser> register(
            @RequestBody RegisterRequest request) {

        PortalUser user = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(user);
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }

    // PROFILE
    @GetMapping("/profile")
    public ResponseEntity<PortalUser> profile(
            Authentication authentication) {

        PortalUser user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(user);
    }

    // LOGOUT
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(
            @RequestHeader("Authorization") String authorization) {

        if (authorization == null || !authorization.startsWith("Bearer ")) {
            return ResponseEntity.badRequest().body(
                    Map.of("message", "Bearer token is required")
            );
        }

        String token = authorization.substring(7).trim();

        authService.logout(token);

        return ResponseEntity.ok(
                Map.of("message", "Logout successful")
        );
    }
}