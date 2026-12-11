
package com.example.MiniJob.service;

import com.example.MiniJob.dto.RegisterRequest;
import com.example.MiniJob.dto.LoginRequest;
import com.example.MiniJob.dto.AuthResponse;
import com.example.MiniJob.dto.UpdateProfileRequest;
import com.example.MiniJob.dto.UpdateProfileResponse;
import com.example.MiniJob.dto.ChangePasswordRequest;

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
        user.setPassword(passwordEncoder.encode(request.password()));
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

    // UPDATE PROFILE
    public UpdateProfileResponse updateProfile(
            String currentEmail,
            String token,
            UpdateProfileRequest request) {

        if (request.fullName() == null || request.fullName().isBlank()
                || request.email() == null || request.email().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Name and email are required"
            );
        }

        String newEmail = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (!newEmail.contains("@")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Enter a valid email address"
            );
        }

        PortalUser user = userRepository.findByEmail(currentEmail)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        // Check whether another account already uses this email
        if (!newEmail.equalsIgnoreCase(user.getEmail())
                && userRepository.existsByEmail(newEmail)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This email is already registered"
            );
        }

        user.setFullName(request.fullName().trim());
        user.setEmail(newEmail);
        user.setLocation(
                request.location() == null ? "" : request.location().trim()
        );
        user.setSkills(
                request.skills() == null ? "" : request.skills().trim()
        );

        PortalUser updatedUser = userRepository.save(user);

        // Revoke the old token and issue a new one
        revokeToken(token);

        String newToken = jwtService.generateToken(updatedUser);

        return new UpdateProfileResponse(
                "Profile updated successfully",
                newToken,
                "Bearer",
                updatedUser
        );
    }

    // CHANGE PASSWORD
    public AuthResponse changePassword(
            String email,
            String token,
            ChangePasswordRequest request) {

        if (request.currentPassword() == null
                || request.newPassword() == null
                || request.confirmPassword() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "All password fields are required"
            );
        }

        if (request.newPassword().length() < 8) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "New password must contain at least 8 characters"
            );
        }

        if (!request.newPassword().equals(request.confirmPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "New password and confirm password do not match"
            );
        }

        if (request.currentPassword().equals(request.newPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "New password must be different from current password"
            );
        }

        PortalUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        // Verify current password
        if (!passwordEncoder.matches(
                request.currentPassword(),
                user.getPassword())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Current password is incorrect"
            );
        }

        // Encrypt and save new password
        user.setPassword(passwordEncoder.encode(request.newPassword()));

        userRepository.save(user);

        // Revoke old token and issue a fresh one
        revokeToken(token);

        String newToken = jwtService.generateToken(user);

        return new AuthResponse(
                "Password changed successfully",
                newToken,
                "Bearer"
        );
    }

    // LOGOUT
    public void logout(String token) {
        revokeToken(token);
    }

    // REVOKE JWT TOKEN
    private void revokeToken(String token) {

        var claims = jwtService.extractAllClaims(token);

        String tokenHash = jwtService.hashToken(token);

        if (revokedTokenRepository.existsByTokenHash(tokenHash)) {
            return;
        }

        RevokedToken revokedToken = new RevokedToken(
                tokenHash,
                claims.getExpiration()
        );

        revokedTokenRepository.save(revokedToken);
    }
}
