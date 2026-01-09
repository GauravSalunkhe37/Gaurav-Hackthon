package com.listeners;

import com.aventstack.extentreports.Status;
import com.hackathon.reports.ExtentManager;
import com.hackathon.utils.ScreenshotUtil;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentTestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.getInstance();
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getInstance()
            .createTest(result.getMethod().getMethodName())
            .log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = (WebDriver) result.getTestContext().getAttribute("driver");
        String testName = result.getMethod().getMethodName();
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, testName);

        ExtentManager.getInstance()
            .createTest(testName)
            .fail(result.getThrowable())
            .addScreenCaptureFromPath(screenshotPath);
    }


    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.getInstance()
            .createTest(result.getMethod().getMethodName())
            .log(Status.SKIP, "Test skipped");
    }
}
