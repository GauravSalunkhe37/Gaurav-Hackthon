package com.hackathon.ui;

import com.hackathon.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminDashboardTest extends BaseTest {

    @Test
    public void adminShouldSeeAllTabs() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("admin@example.com", "admin123");

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(dashboardPage.isUsersTabVisible(), "Users tab should be visible to Admin");
        Assert.assertTrue(dashboardPage.isWorkflowsTabVisible(), "Workflows tab should be visible to Admin");
        Assert.assertTrue(dashboardPage.isReportsTabVisible(), "Reports tab should be visible to Admin");
        Assert.assertTrue(dashboardPage.isSettingsTabVisible(), "Settings tab should be visible to Admin");
    }
}
