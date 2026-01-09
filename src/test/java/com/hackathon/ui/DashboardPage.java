package com.hackathon.ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    @SuppressWarnings("unused")
	private WebDriver driver;
    private WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By usersTab = By.xpath("//span[contains(text(),'Users')]");
    private By workflowsTab = By.xpath("//span[contains(text(),'Workflows')]");
    private By reportsTab = By.xpath("//span[contains(text(),'Reports')]");
    private By settingsTab = By.xpath("//span[contains(text(),'Settings')]");

    // Role-based visibility checks
    public boolean isUsersTabVisible() {
        return isElementVisible(usersTab);
    }

    public boolean isWorkflowsTabVisible() {
        return isElementVisible(workflowsTab);
    }

    public boolean isReportsTabVisible() {
        return isElementVisible(reportsTab);
    }

    public boolean isSettingsTabVisible() {
        return isElementVisible(settingsTab);
    }

    // Generic method to check visibility
    private boolean isElementVisible(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
