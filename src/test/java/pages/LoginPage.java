package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private By usernameField = By.id("UserName");
    private By passwordField = By.id("Password");
    private By loginBtn = By.xpath("//button[@class='btn btn-primary']");
    private By errorMsg = By.className("error-msg");
    private By dashboard = By.xpath("//a[text()='Admin']");
    private By userNamevalidationMsg = By.id("UserName_validationMessage");
    private By passwordvalidationMsg = By.id("Password_validationMessage");
    private By resetPassword = By.xpath("//a[normalize-space()='Reset your password']");
    private By profile = By.xpath("//div[@id='UserName']");
    private By logoutBtn = By.xpath("//button[@title='Logout']");
    private By createLink = By.xpath("//a[text()='Create']");
    private By createAccountHeading = By.tagName("//h1");


    // Login
    public void login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
    }

    // Click login button
    public void clickLoginButton(){
        click(loginBtn);
    }

    // Get validation message for username
    public String getUsernameValidationMsg(){
        return getText(userNamevalidationMsg);
    }

    // get validation message for password
    public String getPasswordValidationMsg(){
        return getText(passwordvalidationMsg);
    }

    // Click on the reset password link
    public void clickResetPasswordLink(){
        click(resetPassword);
    }

    // Perform logout
    public void logout(){
        click(profile);
        click(logoutBtn);
    }

    // Click on the Create link on login page
    public void clickCreateLink(){
        click(createLink);
    }

    //Get Heading of the Create Account page
    public boolean isCreateAccountHeadindDisplayed(){
       return isDisplayed(createAccountHeading);
    }
}


