package com.example.MiniJob.service;

import com.example.MiniJob.model.Application;
import com.example.MiniJob.model.Job;
import com.example.MiniJob.model.PortalUser;
import com.example.MiniJob.repository.ApplicationRepository;
import com.example.MiniJob.repository.JobRepository;
import com.example.MiniJob.repository.PortalUserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final PortalUserRepository userRepository;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            JobRepository jobRepository,
            PortalUserRepository userRepository) {

        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    // User applies for a job
    public Application applyForJob(String email, Long jobId) {

        PortalUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (!"Job Seeker".equalsIgnoreCase(user.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Only job seekers can apply");
        }

        if (!"Active".equalsIgnoreCase(user.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Your account is inactive");
        }

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Job not found"));

        if (!"Active".equalsIgnoreCase(job.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "This job is not active");
        }

        if (applicationRepository.existsByUserIdAndJobId(
                user.getId(), job.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "You have already applied for this job");
        }

        Application application = new Application();

        application.setId(System.currentTimeMillis());
        application.setUserId(user.getId());
        application.setUserName(user.getFullName());
        application.setUserEmail(user.getEmail());

        application.setJobId(job.getId());
        application.setJobTitle(job.getTitle());
        application.setCompany(job.getCompany());

        application.setAppliedDate(LocalDate.now().toString());
        application.setStatus("Pending");

        Application saved = applicationRepository.save(application);

        // Update the job's applicant count
        job.setApplicantsCount(job.getApplicantsCount() + 1);
        jobRepository.save(job);

        // Update the user's applied job count
        user.setAppliedJobsCount(
                user.getAppliedJobsCount() + 1);
        userRepository.save(user);

        return saved;
    }

    // Admin views all applications
    public List<Application> getAllApplications() {
        return applicationRepository.findAllByOrderByAppliedDateDesc();
    }

    // User views their own applications
    public List<Application> getMyApplications(String email) {

        PortalUser user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        return applicationRepository
                .findByUserIdOrderByAppliedDateDesc(user.getId());
    }

    // Admin updates application status
    public void updateStatus(Long id, String status) {

        if (status == null ||
                !List.of("Pending", "Shortlisted", "Selected", "Rejected")
                        .contains(status)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Invalid application status");
        }

        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Application not found"));

        application.setStatus(status);
        applicationRepository.save(application);
    }
}