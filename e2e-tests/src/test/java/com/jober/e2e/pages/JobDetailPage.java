package com.jober.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JobDetailPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By saveBtn = By.xpath("//button[contains(text(), 'u') or contains(@class, 'save')]");
    private By applyBtn = By.xpath("//button[contains(text(), 'tuy') or contains(text(), 'Apply')]");
    private By confirmApplyBtn = By.xpath("//button[contains(text(), 'nh') or contains(text(), 'Confirm')]");
    private By appliedStatus = By.xpath("//*[contains(text(), 'tuy') or contains(text(), 'Applied')]");

    public JobDetailPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void saveJob() {
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
    }

    public void applyJob() {
        wait.until(ExpectedConditions.elementToBeClickable(applyBtn)).click();
        try { Thread.sleep(2000); } catch (Exception e) {}
        wait.until(ExpectedConditions.elementToBeClickable(confirmApplyBtn)).click();
    }

    public String getMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'alert') or contains(@class, 'toast') or contains(@class, 'message')]"))).getText();
        } catch (Exception e) {
            return "No message found";
        }
    }

    public boolean isApplied() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(appliedStatus)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
