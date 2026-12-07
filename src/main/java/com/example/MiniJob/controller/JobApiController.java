
package com.example.MiniJob.controller;

import com.example.MiniJob.model.Job;
import com.example.MiniJob.repository.JobRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class JobApiController {

    private final JobRepository jobRepository;

    public JobApiController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // Get all active jobs
    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {

        List<Job> jobs = jobRepository.findAll()
                .stream()
                .filter(job -> "Active".equalsIgnoreCase(job.getStatus()))
                .toList();

        return ResponseEntity.ok(jobs);
    }

    // Get a single job by ID
    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {

        return jobRepository.findById(id)
                .filter(job -> "Active".equalsIgnoreCase(job.getStatus()))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
