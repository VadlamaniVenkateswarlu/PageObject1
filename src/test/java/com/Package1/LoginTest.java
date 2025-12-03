package com.Package1;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginToSauceDemo() throws InterruptedException {

        LoginPage lp = new LoginPage(driver);
        Thread.sleep(2000);

        lp.enterUsername("venkateshwarluvadlamani9@gmail.com\r\n"
        		+ "");        Thread.sleep(2000);

        lp.enterPassword("Test@1234");        Thread.sleep(2000);
        

        lp.clickLogin();
        Thread.sleep(5000);
        
    }
}
