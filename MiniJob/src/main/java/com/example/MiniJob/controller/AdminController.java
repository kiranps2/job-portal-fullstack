package com.example.MiniJob.controller;

import com.example.MiniJob.model.Job;
import com.example.MiniJob.service.AdminDummyService;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.MiniJob.service.ApplicationService;
import com.example.MiniJob.model.Application;
@Controller
public class AdminController {

    private final AdminDummyService adminDummyService;
    private final ApplicationService applicationService;
    public AdminController(
        AdminDummyService adminDummyService,
        ApplicationService applicationService) {

    this.adminDummyService = adminDummyService;
    this.applicationService = applicationService;
    }

    @GetMapping("/")
    public String homeRedirect() {
        return "redirect:/admin";
    }

    // 1. Admin Home / Dashboard Page
    @GetMapping({"/admin", "/admin/dashboard"})
    public String adminHome(Model model) {
        model.addAttribute("activeMenu", "dashboard");
        model.addAttribute("pageTitle", "Admin Dashboard");
        model.addAttribute("totalJobs", adminDummyService.getAllJobs().size());
        model.addAttribute("activeJobs", adminDummyService.countActiveJobs());
        model.addAttribute("draftJobs", adminDummyService.countDraftJobs());
        model.addAttribute("totalUsers", adminDummyService.getAllUsers().size());
        model.addAttribute("activeUsers", adminDummyService.countActiveUsers());
        model.addAttribute("totalApplicants", adminDummyService.countTotalApplicants());
        model.addAttribute("recentJobs", adminDummyService.getAllJobs().stream().limit(4).toList());
        model.addAttribute("recentUsers", adminDummyService.getAllUsers().stream().limit(4).toList());
        return "admin/dashboard";
    }

    // 2. Manage Jobs Page (List + Filter)
    @GetMapping("/admin/jobs")
    public String manageJobs(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String type,
            Model model) {
        model.addAttribute("activeMenu", "jobs");
        model.addAttribute("pageTitle", "Manage Jobs");
        model.addAttribute("jobs", adminDummyService.filterJobs(keyword, status, type));
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedStatus", status == null ? "ALL" : status);
        model.addAttribute("selectedType", type == null ? "ALL" : type);
        return "admin/jobs";
    }

    // 3. Job Upload Page
    @GetMapping("/admin/jobs/upload")
    public String showUploadJobForm(Model model) {
        Job job = new Job();
        job.setStatus("Active");
        job.setEmploymentType("Full-time");
        model.addAttribute("activeMenu", "upload");
        model.addAttribute("pageTitle", "Upload New Job");
        model.addAttribute("job", job);
        return "admin/job-upload";
    }

    @PostMapping("/admin/jobs/upload")
    public String handleUploadJob(@ModelAttribute("job") Job job, RedirectAttributes redirectAttributes) {
        Job created = adminDummyService.createJob(job);
        redirectAttributes.addFlashAttribute("successMessage",
                "Job \"" + created.getTitle() + "\" uploaded to dummy store (ID #" + created.getId() + ").");
        return "redirect:/admin/jobs";
    }

    // 4. Job Edit Page
    @GetMapping("/admin/jobs/{id}/edit")
    public String showEditJobForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return adminDummyService.getJobById(id)
                .map(job -> {
                    model.addAttribute("activeMenu", "jobs");
                    model.addAttribute("pageTitle", "Edit Job");
                    model.addAttribute("job", job);
                    return "admin/job-edit";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Job #" + id + " was not found.");
                    return "redirect:/admin/jobs";
                });
    }

    @PostMapping("/admin/jobs/{id}/edit")
    public String handleEditJob(@PathVariable Long id, @ModelAttribute("job") Job job,
                                RedirectAttributes redirectAttributes) {
        boolean updated = adminDummyService.updateJob(id, job);
        if (updated) {
            redirectAttributes.addFlashAttribute("successMessage",
                    "Job #" + id + " (\"" + job.getTitle() + "\") updated successfully.");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Job #" + id + " was not found.");
        }
        return "redirect:/admin/jobs";
    }

    // 5. Job Delete Confirmation Page & Action
    @GetMapping("/admin/jobs/{id}/delete")
    public String showDeleteJobPage(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return adminDummyService.getJobById(id)
                .map(job -> {
                    model.addAttribute("activeMenu", "jobs");
                    model.addAttribute("pageTitle", "Delete Job");
                    model.addAttribute("job", job);
                    return "admin/job-delete";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Job #" + id + " was not found.");
                    return "redirect:/admin/jobs";
                });
    }

    @PostMapping("/admin/jobs/{id}/delete")
    public String handleDeleteJob(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = adminDummyService.deleteJob(id);
        if (deleted) {
            redirectAttributes.addFlashAttribute("successMessage", "Job #" + id + " deleted successfully.");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Job #" + id + " was not found.");
        }
        return "redirect:/admin/jobs";
    }

    // 6. View Users Page
    @GetMapping("/admin/users")
    public String viewUsers(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String status,
            Model model) {
        model.addAttribute("activeMenu", "users");
        model.addAttribute("pageTitle", "View Users");
        model.addAttribute("users", adminDummyService.filterUsers(keyword, role, status));
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedRole", role == null ? "ALL" : role);
        model.addAttribute("selectedStatus", status == null ? "ALL" : status);
        model.addAttribute("totalUsers", adminDummyService.getAllUsers().size());
        model.addAttribute("activeUsers", adminDummyService.countActiveUsers());
        return "admin/users";
    }

    @PostMapping("/admin/users/{id}/toggle-status")
    public String toggleUserStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        adminDummyService.toggleUserStatus(id);
        redirectAttributes.addFlashAttribute("successMessage", "Updated status for user #" + id + ".");
        return "redirect:/admin/users";
    }
    // View all job applications
@GetMapping("/admin/applications")
public String viewApplications(Model model) {

    List<Application> applications =
            applicationService.getAllApplications();

    model.addAttribute("activeMenu", "applications");
    model.addAttribute("pageTitle", "Job Applications");
    model.addAttribute("applications", applications);
    model.addAttribute("totalApplications", applications.size());

    return "admin/applications";
}

// Update application status
@PostMapping("/admin/applications/{id}/status")
public String updateApplicationStatus(
        @PathVariable Long id,
        @RequestParam String status,
        RedirectAttributes redirectAttributes) {

    applicationService.updateStatus(id, status);

    redirectAttributes.addFlashAttribute(
            "successMessage", "Application status updated successfully.");

    return "redirect:/admin/applications";
}
}
