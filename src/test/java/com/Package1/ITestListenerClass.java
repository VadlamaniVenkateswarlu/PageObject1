package com.Package1;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ITestListenerClass extends BaseTest implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        if (driver != null) {
            String testName = result.getName(); // Correct method
            CaptureScreenshot(testName + ".jpg");
        } else {
            System.out.println("Driver is null, cannot take screenshot!");
        }
    }

   
}
