
package com.example.MiniJob.service;

import com.example.MiniJob.model.Job;
import com.example.MiniJob.model.PortalUser;
import com.example.MiniJob.repository.JobRepository;
import com.example.MiniJob.repository.PortalUserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AdminDummyService {

    private final JobRepository jobRepository;
    private final PortalUserRepository userRepository;

    public AdminDummyService(JobRepository jobRepository,
                             PortalUserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    // Get all jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // Filter jobs
    public List<Job> filterJobs(String keyword, String status, String type) {

        return jobRepository.findAll().stream()

                .filter(job -> keyword == null || keyword.isBlank()
                        || job.getTitle().toLowerCase().contains(keyword.toLowerCase())
                        || job.getCompany().toLowerCase().contains(keyword.toLowerCase())
                        || job.getLocation().toLowerCase().contains(keyword.toLowerCase()))

                .filter(job -> status == null || status.isBlank()
                        || status.equalsIgnoreCase("ALL")
                        || job.getStatus().equalsIgnoreCase(status))

                .filter(job -> type == null || type.isBlank()
                        || type.equalsIgnoreCase("ALL")
                        || job.getEmploymentType().equalsIgnoreCase(type))

                .toList();
    }

    // Get job by ID
    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }

    // Create job
    public Job createJob(Job job) {

        if (job.getId() == null) {
            job.setId(System.currentTimeMillis());
        }

        if (job.getPostedDate() == null || job.getPostedDate().isBlank()) {
            job.setPostedDate(LocalDate.now().toString());
        }

        if (job.getStatus() == null || job.getStatus().isBlank()) {
            job.setStatus("Active");
        }

        return jobRepository.save(job);
    }

    // Update job
    public boolean updateJob(Long id, Job updated) {

        Optional<Job> existingOpt = jobRepository.findById(id);

        if (existingOpt.isEmpty()) {
            return false;
        }

        Job existing = existingOpt.get();

        existing.setTitle(updated.getTitle());
        existing.setCompany(updated.getCompany());
        existing.setLocation(updated.getLocation());
        existing.setEmploymentType(updated.getEmploymentType());
        existing.setCategory(updated.getCategory());
        existing.setSalaryRange(updated.getSalaryRange());
        existing.setExperienceLevel(updated.getExperienceLevel());
        existing.setStatus(updated.getStatus());
        existing.setDescription(updated.getDescription());
        existing.setRequirements(updated.getRequirements());

        jobRepository.save(existing);

        return true;
    }

    // Delete job
    public boolean deleteJob(Long id) {

        if (!jobRepository.existsById(id)) {
            return false;
        }

        jobRepository.deleteById(id);

        return true;
    }

    // Get all users
    public List<PortalUser> getAllUsers() {
        return userRepository.findAll();
    }

    // Filter users
    public List<PortalUser> filterUsers(String keyword, String role, String status) {

        return userRepository.findAll().stream()

                .filter(user -> keyword == null || keyword.isBlank()
                        || user.getFullName().toLowerCase().contains(keyword.toLowerCase())
                        || user.getEmail().toLowerCase().contains(keyword.toLowerCase())
                        || user.getLocation().toLowerCase().contains(keyword.toLowerCase()))

                .filter(user -> role == null || role.isBlank()
                        || role.equalsIgnoreCase("ALL")
                        || user.getRole().equalsIgnoreCase(role))

                .filter(user -> status == null || status.isBlank()
                        || status.equalsIgnoreCase("ALL")
                        || user.getStatus().equalsIgnoreCase(status))

                .toList();
    }

    // Get user by ID
    public Optional<PortalUser> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Change user status
    public void toggleUserStatus(Long id) {

        getUserById(id).ifPresent(user -> {

            if ("Active".equalsIgnoreCase(user.getStatus())) {
                user.setStatus("Suspended");
            } else {
                user.setStatus("Active");
            }

            userRepository.save(user);
        });
    }

    // Dashboard statistics
    public long countActiveJobs() {
        return jobRepository.findAll().stream()
                .filter(j -> "Active".equalsIgnoreCase(j.getStatus()))
                .count();
    }

    public long countDraftJobs() {
        return jobRepository.findAll().stream()
                .filter(j -> "Draft".equalsIgnoreCase(j.getStatus()))
                .count();
    }

    public int countTotalApplicants() {
        return jobRepository.findAll().stream()
                .mapToInt(Job::getApplicantsCount)
                .sum();
    }

    public long countActiveUsers() {
        return userRepository.findAll().stream()
                .filter(u -> "Active".equalsIgnoreCase(u.getStatus()))
                .count();
    }
}
