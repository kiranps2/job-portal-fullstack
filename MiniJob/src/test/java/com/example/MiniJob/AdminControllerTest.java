package com.example.MiniJob;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AdminControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void rootRedirectsToAdminDashboard() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin"));
    }

    @Test
    void adminHomePageLoads() throws Exception {
        mockMvc.perform(get("/admin"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Admin Home")))
                .andExpect(content().string(containsString("Recent Job Postings")))
                .andExpect(content().string(containsString("Recent Users")));
    }

    @Test
    void manageJobsPageLoads() throws Exception {
        mockMvc.perform(get("/admin/jobs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("All Job Listings")))
                .andExpect(content().string(containsString("Senior Java Spring Boot Developer")));
    }

    @Test
    void uploadEditAndDeleteJobFlowWorksInMemory() throws Exception {
        mockMvc.perform(get("/admin/jobs/upload"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Publish Job")));

        mockMvc.perform(post("/admin/jobs/upload")
                        .param("title", "QA Automation Engineer")
                        .param("company", "TestLabs")
                        .param("location", "Remote")
                        .param("category", "Quality")
                        .param("employmentType", "Full-time")
                        .param("experienceLevel", "2-4 Years")
                        .param("salaryRange", "$40,000 - $55,000")
                        .param("status", "Active")
                        .param("description", "Build automated test suites.")
                        .param("requirements", "Java, Playwright"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/jobs"));

        mockMvc.perform(get("/admin/jobs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("QA Automation Engineer")));

        mockMvc.perform(get("/admin/jobs/101/edit"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Save Changes")));

        mockMvc.perform(post("/admin/jobs/101/edit")
                        .param("title", "Principal Java Engineer")
                        .param("company", "CloudScale Technologies")
                        .param("location", "Bengaluru, India")
                        .param("category", "Engineering")
                        .param("employmentType", "Full-time")
                        .param("experienceLevel", "5+ Years")
                        .param("salaryRange", "$65,000 - $85,000")
                        .param("status", "Active")
                        .param("description", "Lead Java platform architecture.")
                        .param("requirements", "Java 21, Spring Boot"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/jobs"));

        mockMvc.perform(get("/admin/jobs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Principal Java Engineer")));

        mockMvc.perform(get("/admin/jobs/101/delete"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Confirm Job Deletion")));

        mockMvc.perform(post("/admin/jobs/101/delete"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/admin/jobs"));
    }

    @Test
    void viewUsersPageLoads() throws Exception {
        mockMvc.perform(get("/admin/users"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Portal Users Directory")))
                .andExpect(content().string(containsString("Aarav Sharma")));
    }

    @Test
    void adminStylesheetIsAccessible() throws Exception {
        mockMvc.perform(get("/css/admin.css"))
                .andExpect(status().isOk());
    }
}
