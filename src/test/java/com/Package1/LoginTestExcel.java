package com.Package1;

import org.testng.annotations.Test;


import org.testng.annotations.DataProvider;

import org.testng.Assert;

public class LoginTestExcel extends BaseTest {

    LoginPage lp;

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String path = "testData/LoginData.xlsx";  // relative path
        ExcelReader excel = new ExcelReader(path);
        return excel.getSheetData("Sheet1");
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, String expectedResult) throws InterruptedException {
        lp = new LoginPage(driver);

        lp.enterUsername(username);
        lp.enterPassword(password);
        lp.clickLogin();
        Thread.sleep(2000); // replace with WebDriverWait if needed

        if (expectedResult.equalsIgnoreCase("success")) {
            Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "Login failed for: " + username);
        } else {
            Assert.assertTrue(driver.getPageSource().contains("Invalid username or password"),
                    "Error message missing for: " + username);
        }

        // Navigate back for next iteration
        driver.get("https://easycom.quickeselling.com/login.html");
        Thread.sleep(1000);
    }

   
    
}
