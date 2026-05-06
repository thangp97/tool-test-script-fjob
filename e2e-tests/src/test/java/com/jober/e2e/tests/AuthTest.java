package com.jober.e2e.tests;

import com.jober.e2e.pages.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class AuthTest extends BaseTest {

    @Test
    public void testLogin_WrongPassword() {
        driver.get(baseUrl);
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login("0988076420", "wrongpass");
        
        // Wait and check for error message
        assertTrue("Should show error message", driver.getPageSource().contains("không đúng") || driver.getPageSource().contains("Invalid"));
    }

    @Test
    public void testLogin_EmptyFields() {
        driver.get(baseUrl);
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login("", "");
        
        // Check for validation message
        assertTrue(driver.getPageSource().contains("bắt buộc") || driver.getPageSource().contains("required"));
    }

    @Test
    public void testRegister_NewCandidate() {
        driver.get(baseUrl);
        RegistrationPage regPage = new RegistrationPage(driver, wait);
        String randomPhone = "0" + (System.currentTimeMillis() % 1000000000);
        regPage.register(randomPhone, "123456", "Test User");
        
        assertTrue("Should show success registration", driver.getPageSource().contains("thành công") || driver.getPageSource().contains("Success"));
    }
}
