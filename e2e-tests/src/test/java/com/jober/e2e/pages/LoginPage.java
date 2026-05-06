package com.jober.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators - Updated to be more robust
    private By openLoginFormBtn = By.xpath("//*[contains(text(), 'Đăng nhập') or contains(text(), 'Đăng ký') or contains(@class, 'login')]");
    private By emailField = By.xpath("//input[@type='email' or @type='text' or contains(@placeholder, 'Email') or contains(@placeholder, 'Số điện thoại') or contains(@name, 'phone') or contains(@name, 'username')]");
    private By passwordField = By.xpath("//input[@type='password' or contains(@placeholder, 'Mật khẩu')]");
    private By loginButton = By.xpath("//form//*[@type='submit' or contains(text(), 'nhập') or contains(text(), 'Login') or contains(@class, 'login')] | //button[contains(text(), 'nhập')]");
    private By welcomeMessage = By.xpath("//*[contains(text(), 'Chào') or contains(text(), 'Welcome') or @id='welcome-msg']");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void login(String email, String password) {
        // 1. Click the "Login/Register" button to open the form
        wait.until(ExpectedConditions.elementToBeClickable(openLoginFormBtn)).click();

        // 2. Wait for the form fields and fill them
        WebElement emailEl = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        emailEl.clear();
        emailEl.sendKeys(email);

        WebElement passEl = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passEl.clear();
        passEl.sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

        // 3. Wait for slow system response (requested 10000ms)
        try {
            Thread.sleep(10000);
            driver.navigate().refresh(); // Force refresh to ensure home page elements are loaded
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public boolean isLoginSuccessful() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
