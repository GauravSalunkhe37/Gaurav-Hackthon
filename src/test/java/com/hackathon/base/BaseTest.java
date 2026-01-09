package com.hackathon.base;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp(Method method, ITestContext context) {
        driver = DriverFactory.getDriver();
        context.setAttribute("driver", driver);
    }


    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
