package com.jober.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class JobSearchPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By searchInput = By.xpath("//input[contains(@placeholder, 'tìm kiếm') or contains(@placeholder, 'Search') or contains(@class, 'search')]");
    private By searchButton = By.xpath("//button[contains(text(), 'Tìm kiếm') or contains(text(), 'Search') or contains(@class, 'search')] | //button[@type='submit' and ancestor::*[contains(@class, 'search')]]");
    private By jobCards = By.cssSelector(".job-card, .job-item");
    private By locationFilter = By.id("filter-location");
    private By salaryFilter = By.id("filter-salary");
    private By noResultsMsg = By.xpath("//*[contains(text(), 'Không tìm thấy công việc')]");

    public JobSearchPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void search(String keyword) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(keyword);
        driver.findElement(searchButton).click();
    }

    public void applyFilters(String location, String salary) {
        // Implementation depends on UI (dropdown, checkbox, etc.)
        // Example for dropdown:
        // new Select(driver.findElement(locationFilter)).selectByVisibleText(location);
    }

    public int getResultsCount() {
        wait.until(ExpectedConditions.presenceOfElementLocated(jobCards));
        return driver.findElements(jobCards).size();
    }

    public boolean isNoResultsDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(noResultsMsg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickJobByIndex(int index) {
        List<WebElement> jobs = driver.findElements(jobCards);
        if (index < jobs.size()) {
            jobs.get(index).click();
        }
    }
}
