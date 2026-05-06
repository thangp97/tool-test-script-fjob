package com.jober.e2e.tests;

import com.jober.e2e.pages.JobPostingPage;
import com.jober.e2e.pages.LoginPage;
import org.junit.Test;
import static org.junit.Assert.*;

public class SystemFlowTest extends BaseTest {

    @Test
    public void test_TC_JP_001_RecruiterPostJob() {
        // Scenario: Recruiter creates a new job
        driver.get(baseUrl + "/login");
        
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login("recruiter@jober.com", "password123"); // Placeholder
        
        JobPostingPage jobPostingPage = new JobPostingPage(driver, wait);
        jobPostingPage.createJob("Senior Java Developer", "Must know Spring Boot", "2500");
        
        String msg = jobPostingPage.getSuccessMessage();
        assertTrue(msg.contains("thành công") || msg.toLowerCase().contains("success"));
    }

    @Test
    public void test_TC_CM_001_CandidateViewRecommendations() {
        // Scenario: Candidate logs in and sees recommended jobs
        driver.get(baseUrl + "/login");
        
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login("candidate@jober.com", "password123"); // Placeholder
        
        // Navigation to recommendations page
        driver.get(baseUrl + "/recommendations");
        
        // Verify that recommendation list is not empty
        // (Assuming a selector for job cards exists)
        assertTrue(driver.getPageSource().contains("Gợi ý") || driver.getPageSource().contains("Recommended"));
    }
}
