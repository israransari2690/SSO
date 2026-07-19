package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResetPasswordPage extends BasePage {

    // Constructor
    public ResetPasswordPage(WebDriver driver){
        super(driver);
    }

    // Locators
    private By emailField = By.id("Email");
    private By continueBtn = By.xpath("//button[@class='btn btn-primary']");
    private By OtpHeading = By.tagName("h2");
    private By emailValidationMessage = By.id("Email_validationMessage");


    // Action
    public void enterEmail(String email){
        type(emailField,email);
    }

    //Click continue button
    public void clickContinue(){
        click(continueBtn);
    }

    public String getEmailValidationMessage(){
          return getText(emailValidationMessage);
    }
}
