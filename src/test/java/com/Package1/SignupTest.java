package com.Package1;

import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

    @Test
    public void fillSignupForm() throws InterruptedException {

        SignupPage sig = new SignupPage(driver);

        // Click CREATE AN ACCOUNT
        sig.clickLink();

        Thread.sleep(2000); // small wait (optional but safe)

        sig.enterFirstName("Venkatesh");
        Thread.sleep(2000);
        sig.enterLastName("Vadlamani");
        Thread.sleep(2000);

        sig.selectCountry("India");
        Thread.sleep(2000);// works
        sig.selectPhoneCode();  
        Thread.sleep(2000);// fixed

        sig.enterMobileNumber("9876543210");
        Thread.sleep(2000);
        
        sig.enterEmail("chari@gmail.com");
        sig.enterPassword("Password123");
        Thread.sleep(2000);
        sig.enterConfirmPassword("Password123");
        Thread.sleep(2000);
        sig.acceptPrivacy();
        Thread.sleep(2000);

        sig.clickSubmit();
        Thread.sleep(2000);
    }
}
