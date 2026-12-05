package com.example.MiniJob.service;

import com.example.MiniJob.dto.RegisterRequest;
import com.example.MiniJob.dto.LoginRequest;
import com.example.MiniJob.dto.AuthResponse;

import com.example.MiniJob.model.PortalUser;
import com.example.MiniJob.model.RevokedToken;

import com.example.MiniJob.repository.PortalUserRepository;
import com.example.MiniJob.repository.RevokedTokenRepository;

import com.example.MiniJob.security.JwtService;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Locale;

@Service
public class AuthService {

    private final PortalUserRepository userRepository;
    private final RevokedTokenRepository revokedTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            PortalUserRepository userRepository,
            RevokedTokenRepository revokedTokenRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.revokedTokenRepository = revokedTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // REGISTER
    public PortalUser register(RegisterRequest request) {

        if (request.fullName() == null || request.fullName().isBlank()
                || request.email() == null || request.email().isBlank()
                || request.password() == null || request.password().length() < 8) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Name, email and password of at least 8 characters are required"
            );
        }

        String email = request.email().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already registered"
            );
        }

        PortalUser user = new PortalUser();

        user.setId(System.currentTimeMillis());
        user.setFullName(request.fullName().trim());
        user.setEmail(email);

        // Encrypt password
        user.setPassword(passwordEncoder.encode(request.password()));

        // Do not allow public registration as admin
        user.setRole("Job Seeker");
        user.setStatus("Active");

        user.setLocation(request.location() == null ? "" : request.location());
        user.setSkills(request.skills() == null ? "" : request.skills());
        user.setJoinedDate(LocalDate.now().toString());
        user.setAppliedJobsCount(0);

        return userRepository.save(user);
    }

    // LOGIN
    public AuthResponse login(LoginRequest request) {

        if (request.email() == null || request.password() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email and password are required"
            );
        }

        String email = request.email().trim().toLowerCase(Locale.ROOT);

        PortalUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Invalid email or password"
                ));

        if (!passwordEncoder.matches(
                request.password(),
                user.getPassword())) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid email or password"
            );
        }

        if (!"Active".equalsIgnoreCase(user.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Your account is inactive"
            );
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(
                "Login successful",
                token,
                "Bearer"
        );
    }

    // LOGOUT
    public void logout(String token) {

        var claims = jwtService.extractAllClaims(token);

        if (revokedTokenRepository.existsByTokenHash(
                jwtService.hashToken(token))) {
            return;
        }

        RevokedToken revokedToken = new RevokedToken(
                jwtService.hashToken(token),
                claims.getExpiration()
        );

        revokedTokenRepository.save(revokedToken);
    }
}