package com.hackathon.ui;

import com.hackathon.base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void loginAsAdmin_shouldRedirectToDashboard() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("admin@example.com", "admin123");

        // Wait until URL contains "dashboard"
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean urlMatched = wait.until(ExpectedConditions.urlContains("dashboard"));

        Assert.assertTrue(urlMatched, "Dashboard URL not loaded. Current URL: " + driver.getCurrentUrl());
    }
}
