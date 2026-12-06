package com.example.MiniJob.controller;

import com.example.MiniJob.model.Application;
import com.example.MiniJob.service.ApplicationService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationApiController {

    private final ApplicationService applicationService;

    public ApplicationApiController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Apply for a job
    @PostMapping("/apply/{jobId}")
    public ResponseEntity<Application> apply(
            @PathVariable Long jobId,
            Authentication authentication) {

        Application application = applicationService.applyForJob(
                authentication.getName(), jobId);

        return ResponseEntity.status(HttpStatus.CREATED).body(application);
    }

    // View logged-in user's applications
    @GetMapping("/my")
    public List<Application> myApplications(
            Authentication authentication) {

        return applicationService.getMyApplications(
                authentication.getName());
    }
}