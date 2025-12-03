package com.Package1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SignupPage {

    public  WebDriver driver;

    public SignupPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ----- Locators -----

    @FindBy(linkText = "CREATE AN ACCOUNT")
    private WebElement link;

    @FindBy(id = "first_name")
    private WebElement firstName;

    @FindBy(id = "last_name")
    private WebElement lastName;

    @FindBy(id = "country")
    private WebElement country;

    @FindBy(id = "phone_code")
    private WebElement phoneCode;

    @FindBy(id = "mobile")
    private WebElement mobile;
    
    
    
    @FindBy(id="email")
    private WebElement email;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "repassword")
    private WebElement confirmPassword;

    @FindBy(xpath = "//input[@value='1']")
    private WebElement privacyCheckbox;

    @FindBy(id = "register")
    private WebElement submit;

    // ----- Actions -----

    public void clickLink() {
        link.click();
    }

    public void enterFirstName(String fname) {
        firstName.sendKeys(fname);
    }

    public void enterLastName(String lname) {
        lastName.sendKeys(lname);
    }

    public void selectCountry(String countryName) {
        new Select(country).selectByVisibleText(countryName);
    }

    // FIXED: select phone code properly
    public void selectPhoneCode() {
        new Select(phoneCode).selectByValue("91");   // Best & Reliable
        // OR
        // new Select(phoneCode).selectByVisibleText("IN (+91)");
    }

    public void enterMobileNumber(String mobileNumber) {
        mobile.sendKeys(mobileNumber);
    }

    
    public void enterEmail(String mail) {
        email.sendKeys(mail);
    }

    
    
    public void enterPassword(String pass) {
        password.sendKeys(pass);
    }

    public void enterConfirmPassword(String pass) {
        confirmPassword.sendKeys(pass);
    }

    public void acceptPrivacy() {
        privacyCheckbox.click();
    }

    public void clickSubmit() {
        submit.click();
    }
}
