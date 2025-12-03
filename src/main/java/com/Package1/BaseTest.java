package com.Package1;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public static WebDriver driver;

    @BeforeMethod
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://easycom.quickeselling.com/login.html");
        Thread.sleep(5000);
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(5000);

            driver.quit();
            
        
    }

    public void CaptureScreenshot(String fileName) {
        try {
            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

            // Create folder if it doesn't exist
            File destDir = new File("./Screenshots/");
            if (!destDir.exists()) {
                destDir.mkdir();
            }

            // Add timestamp to avoid overwriting
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File destFile = new File(destDir, fileName.replace(".jpg", "_" + timestamp + ".jpg"));

            FileUtils.copyFile(sourceFile, destFile);
            System.out.println("Screenshot saved successfully: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
