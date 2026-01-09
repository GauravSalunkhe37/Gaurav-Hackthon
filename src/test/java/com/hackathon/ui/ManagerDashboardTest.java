package com.hackathon.ui;

import com.hackathon.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ManagerDashboardTest extends BaseTest {

    @Test
    public void managerShouldSeeLimitedTabs() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("manager@example.com", "manager123");

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(dashboardPage.isUsersTabVisible(), "Users tab should be visible to Manager");
        Assert.assertTrue(dashboardPage.isWorkflowsTabVisible(), "Workflows tab should be visible to Manager");
        Assert.assertTrue(dashboardPage.isReportsTabVisible(), "Reports tab should be visible to Manager");
        Assert.assertFalse(dashboardPage.isSettingsTabVisible(), "Settings tab should NOT be visible to Manager");
    }
}
