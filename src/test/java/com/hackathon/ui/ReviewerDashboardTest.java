package com.hackathon.ui;

import com.hackathon.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ReviewerDashboardTest extends BaseTest {

    @Test
    public void reviewerShouldSeeLimitedTabs() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("reviewer@example.com", "reviewer123");

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertFalse(dashboardPage.isUsersTabVisible(), "Users tab should NOT be visible to Reviewer");
        Assert.assertTrue(dashboardPage.isWorkflowsTabVisible(), "Workflows tab should be visible to Reviewer");
        Assert.assertFalse(dashboardPage.isReportsTabVisible(), "Reports tab should NOT be visible to Reviewer");
        Assert.assertFalse(dashboardPage.isSettingsTabVisible(), "Settings tab should NOT be visible to Reviewer");
    }
}
