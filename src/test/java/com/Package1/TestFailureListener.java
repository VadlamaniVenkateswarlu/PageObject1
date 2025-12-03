package com.Package1;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestFailureListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        // Assuming driver is static in BaseTest; adjust if it's thread-local or passed differently
        WebDriver driver = BaseTest.driver; // Replace with your actual driver access method
        if (driver != null) {
            String testName = result.getMethod().getMethodName();
            ScreenshotUtility.takeScreenshot(driver, testName);
        } else {
            System.out.println("Driver not initialized; skipping screenshot.");
        }
    }

    // Other methods can be left empty or overridden as needed
    @Override
    public void onTestStart(ITestResult result) {}
    @Override
    public void onTestSuccess(ITestResult result) {}
    @Override
    public void onTestSkipped(ITestResult result) {}
    @Override
    public void onStart(org.testng.ITestContext context) {}
    @Override
    public void onFinish(org.testng.ITestContext context) {}
}