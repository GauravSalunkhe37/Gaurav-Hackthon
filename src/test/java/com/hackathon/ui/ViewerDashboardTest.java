package com.hackathon.ui;

import com.hackathon.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ViewerDashboardTest extends BaseTest {

    @Test
    public void viewerShouldSeeOnlyWorkflowTab() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("viewer@example.com", "viewer123");

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertFalse(dashboardPage.isUsersTabVisible(), "Users tab should NOT be visible to Viewer");
        Assert.assertTrue(dashboardPage.isWorkflowsTabVisible(), "Workflows tab should be visible to Viewer");
        Assert.assertFalse(dashboardPage.isReportsTabVisible(), "Reports tab should NOT be visible to Viewer");
        Assert.assertFalse(dashboardPage.isSettingsTabVisible(), "Settings tab should NOT be visible to Viewer");
    }
}
