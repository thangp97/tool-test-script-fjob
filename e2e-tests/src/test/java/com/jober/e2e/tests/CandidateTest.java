package com.jober.e2e.tests;

import com.jober.e2e.pages.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class CandidateTest extends BaseTest {

    @Test
    public void testJobSearch_Success() {
        driver.get(baseUrl);
        new LoginPage(driver, wait).login("0988076420", "123456");

        JobSearchPage searchPage = new JobSearchPage(driver, wait);
        searchPage.search("Java");
        
        assertTrue("Results should be found", searchPage.getResultsCount() > 0);
    }

    @Test
    public void testSaveJob_Success() {
        driver.get(baseUrl);
        new LoginPage(driver, wait).login("0988076420", "123456");

        driver.get(rootUrl + "/jobs/1"); // Direct link to a job
        JobDetailPage detailPage = new JobDetailPage(driver, wait);
        detailPage.saveJob();

        String msg = detailPage.getMessage();
        assertTrue(msg.toLowerCase().contains("thành công") || msg.toLowerCase().contains("success"));
    }

    @Test
    public void testApplyJob_Success() {
        driver.get(baseUrl);
        new LoginPage(driver, wait).login("0988076420", "123456");

        driver.get(baseUrl + "/jobs/1");
        JobDetailPage detailPage = new JobDetailPage(driver, wait);
        detailPage.applyJob();

        assertTrue("Should show applied status", detailPage.isApplied());
    }
}
