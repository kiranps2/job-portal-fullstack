package com.example.MiniJob.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "jobs")
public class Job {

    @Id
    private Long id;
    private String title;
    private String company;
    private String location;
    private String employmentType;
    private String category;
    private String salaryRange;
    private String experienceLevel;
    private String status;
    private String description;
    private String requirements;
    private String postedDate;
    private int applicantsCount;

    public Job() {
    }

    public Job(Long id, String title, String company, String location, String employmentType,
               String category, String salaryRange, String experienceLevel, String status,
               String description, String requirements, String postedDate, int applicantsCount) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.location = location;
        this.employmentType = employmentType;
        this.category = category;
        this.salaryRange = salaryRange;
        this.experienceLevel = experienceLevel;
        this.status = status;
        this.description = description;
        this.requirements = requirements;
        this.postedDate = postedDate;
        this.applicantsCount = applicantsCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSalaryRange() {
        return salaryRange;
    }

    public void setSalaryRange(String salaryRange) {
        this.salaryRange = salaryRange;
    }

    public String getExperienceLevel() {
        return experienceLevel;
    }

    public void setExperienceLevel(String experienceLevel) {
        this.experienceLevel = experienceLevel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRequirements() {
        return requirements;
    }

    public void setRequirements(String requirements) {
        this.requirements = requirements;
    }

    public String getPostedDate() {
        return postedDate;
    }

    public void setPostedDate(String postedDate) {
        this.postedDate = postedDate;
    }

    public int getApplicantsCount() {
        return applicantsCount;
    }

    public void setApplicantsCount(int applicantsCount) {
        this.applicantsCount = applicantsCount;
    }
}
