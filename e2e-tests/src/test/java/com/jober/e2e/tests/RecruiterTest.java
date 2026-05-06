package com.jober.e2e.tests;

import com.jober.e2e.pages.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class RecruiterTest extends BaseTest {

    @Test
    public void testPostJob_Success() {
        driver.get(baseUrl);
        new LoginPage(driver, wait).login("0385678844", "nhung");

        JobPostingPage postPage = new JobPostingPage(driver, wait);
        postPage.navigateToCreateForm(); 
        
        // Check button is disabled initially
        assertFalse("Publish button should be disabled initially", postPage.isPublishButtonEnabled());

        postPage.fillForm("Fullstack Developer", "NodeJS & React", "3000", "Hà Nội", "Công nghệ");

        // Wait for system to enable button
        try { Thread.sleep(2000); } catch (Exception e) {}
        
        assertTrue("Publish button should be enabled after filling form", postPage.isPublishButtonEnabled());
        postPage.clickPublish();

        String msg = postPage.getSuccessMessage();
        assertTrue(msg.toLowerCase().contains("thành công") || msg.toLowerCase().contains("success"));
    }

    @Test
    public void testPostJob_MandatoryFields() {
        driver.get(baseUrl);
        new LoginPage(driver, wait).login("0385678844", "nhung");

        driver.get(rootUrl + "/recruiter/post-job");

        JobPostingPage postPage = new JobPostingPage(driver, wait);
        postPage.createJob("", "", ""); // Empty fields

        // Assuming getSuccessMessage would fail or show error
        // (In real code, we'd have a getErrorMessage method)
        assertTrue(driver.getPageSource().contains("bắt buộc") || driver.getPageSource().contains("required"));
    }
}
