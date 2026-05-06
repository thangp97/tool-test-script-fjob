package com.jober.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JobPostingPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By jobManagementMenu = By.xpath("//*[contains(text(), 'tuy') and (contains(text(), 'ly') or contains(text(), 'Qu') or contains(@class, 'menu'))]");
    private By createJobBtn = By.xpath("//*[contains(text(), 'o tin') or contains(text(), 'mới') or contains(@class, 'create')]");
    
    private By titleInput = By.xpath("//input[contains(@placeholder, 'ieu') or contains(@name, 'title')]");
    private By descInput = By.xpath("//textarea[contains(@placeholder, 'ta') or contains(@name, 'description')]");
    private By salaryInput = By.xpath("//input[contains(@placeholder, 'Luong') or contains(@placeholder, 'ng') or contains(@name, 'salary')]");
    
    // Dropdowns
    private By locationDropdown = By.xpath("//select[contains(@name, 'location') or contains(@id, 'city')]");
    private By industryDropdown = By.xpath("//select[contains(@name, 'industry') or contains(@id, 'category')]");
    
    private By publishBtn = By.xpath("//button[contains(text(), 'ang') or contains(text(), 'Publish') or contains(text(), 'u')]");

    public JobPostingPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void navigateToCreateForm() {
        wait.until(ExpectedConditions.elementToBeClickable(jobManagementMenu)).click();
        try { Thread.sleep(3000); } catch (Exception e) {}
        wait.until(ExpectedConditions.elementToBeClickable(createJobBtn)).click();
        try { Thread.sleep(3000); } catch (Exception e) {}
    }

    public void createJob(String title, String desc, String salary) {
        fillForm(title, desc, salary, "Hà Nội", "Công nghệ");
        clickPublish();
    }

    public void fillForm(String title, String desc, String salary, String location, String industry) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(titleInput)).sendKeys(title);
        driver.findElement(descInput).sendKeys(desc);
        driver.findElement(salaryInput).sendKeys(salary);
        
        // Handling standard dropdowns
        try {
            new Select(driver.findElement(locationDropdown)).selectByIndex(1);
            new Select(driver.findElement(industryDropdown)).selectByIndex(1);
        } catch (Exception e) {
            // If they are custom dropdowns, we would need to click and select
            System.out.println("Dropdown selection failed, might be custom UI.");
        }
    }

    public boolean isPublishButtonEnabled() {
        return driver.findElement(publishBtn).isEnabled();
    }

    public void clickPublish() {
        wait.until(ExpectedConditions.elementToBeClickable(publishBtn)).click();
    }

    public String getSuccessMessage() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class, 'success') or contains(text(), 'thành công')]"))).getText();
        } catch (Exception e) {
            return "No success message";
        }
    }
}
