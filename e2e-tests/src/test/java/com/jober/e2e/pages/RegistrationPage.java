package com.jober.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By openRegisterFormBtn = By.xpath("//*[contains(text(), 'Đăng ký') or contains(@class, 'register')]");
    private By phoneField = By.xpath("//input[contains(@placeholder, 'Số điện thoại') or @name='phone']");
    private By passwordField = By.xpath("//input[@type='password' and contains(@placeholder, 'Mật khẩu')]");
    private By confirmPasswordField = By.xpath("//input[@type='password' and contains(@placeholder, 'Nhập lại')]");
    private By fullNameField = By.xpath("//input[contains(@placeholder, 'Họ tên') or @name='fullname']");
    private By registerBtn = By.xpath("//button[@type='submit' and contains(text(), 'Đăng ký')]");

    public RegistrationPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void register(String phone, String password, String fullName) {
        wait.until(ExpectedConditions.elementToBeClickable(openRegisterFormBtn)).click();
        
        WebElement phoneEl = wait.until(ExpectedConditions.visibilityOfElementLocated(phoneField));
        phoneEl.clear();
        phoneEl.sendKeys(phone);
        
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(password);
        
        WebElement nameEl = driver.findElement(fullNameField);
        nameEl.clear();
        nameEl.sendKeys(fullName);
        
        wait.until(ExpectedConditions.elementToBeClickable(registerBtn)).click();
    }
}
