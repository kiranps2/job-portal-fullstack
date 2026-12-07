
package com.example.MiniJob.controller;

import com.example.MiniJob.model.PortalUser;
import com.example.MiniJob.repository.PortalUserRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserApiController {

    private final PortalUserRepository userRepository;

    public UserApiController(PortalUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Add user using Postman
    @PostMapping
    public ResponseEntity<PortalUser> addUser(
            @RequestBody PortalUser user) {

        // Generate ID
        user.setId(System.currentTimeMillis());

        // Set default values
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("Job Seeker");
        }

        if (user.getStatus() == null || user.getStatus().isBlank()) {
            user.setStatus("Active");
        }

        if (user.getJoinedDate() == null || user.getJoinedDate().isBlank()) {
            user.setJoinedDate(LocalDate.now().toString());
        }

        if (user.getSkills() == null) {
            user.setSkills("");
        }

        user.setAppliedJobsCount(0);

        PortalUser savedUser = userRepository.save(user);

        return ResponseEntity.ok(savedUser);
    }

    // Get all users
    @GetMapping
    public List<PortalUser> getAllUsers() {
        return userRepository.findAll();
    }
}
