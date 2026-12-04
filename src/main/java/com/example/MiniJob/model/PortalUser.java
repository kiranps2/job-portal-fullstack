package com.example.MiniJob.model;

public class PortalUser {
    private Long id;
    private String fullName;
    private String email;
    private String role;
    private String status;
    private String location;
    private String joinedDate;
    private int appliedJobsCount;
    private String skills;

    public PortalUser() {
    }

    public PortalUser(Long id, String fullName, String email, String role, String status,
                      String location, String joinedDate, int appliedJobsCount, String skills) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.status = status;
        this.location = location;
        this.joinedDate = joinedDate;
        this.appliedJobsCount = appliedJobsCount;
        this.skills = skills;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getJoinedDate() {
        return joinedDate;
    }

    public void setJoinedDate(String joinedDate) {
        this.joinedDate = joinedDate;
    }

    public int getAppliedJobsCount() {
        return appliedJobsCount;
    }

    public void setAppliedJobsCount(int appliedJobsCount) {
        this.appliedJobsCount = appliedJobsCount;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getInitials() {
        if (fullName == null || fullName.isBlank()) {
            return "U";
        }
        String[] parts = fullName.trim().split("\\s+");
        if (parts.length == 1) {
            return parts[0].substring(0, 1).toUpperCase();
        }
        return (parts[0].substring(0, 1) + parts[parts.length - 1].substring(0, 1)).toUpperCase();
    }
}
