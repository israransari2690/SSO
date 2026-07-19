package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TeamPage extends BasePage {

    // Constructor
    public TeamPage(WebDriver driver){
        super(driver);
    }

    // Locators
    private By addNewTeamBtn = By.xpath("//span[@class='k-icon k-svg-icon k-svg-i-plus k-button-icon']//*[name()='svg']");
    private By firstName = By.id("FirstName");
    private By lastName = By.id("LastName");
    private By email = By.id("Email");
    private By phoneNumber = By.id("PhoneNumber");
    private By username = By.xpath("//input[@placeholder='Enter user name']");
    private By password = By.id("Password");
    private By confirmPassword = By.id("ConfirmPassword");
    private By createUser = By.xpath("//button[text()='Create User']");
    private By saveChanges = By.xpath("//button[normalize-space()='Save Changes']");

    // Click on the Add New button
    public void clickAddNewBtn(){
        click(addNewTeamBtn);
    }

    public void fillTeamDetail(String fname,String lname,String email_add,String phone,
                               String usaer_name,String pass,String confirmPass){
        type(firstName,fname);
        type(lastName,lname);
        type(email,email_add);
        type(phoneNumber,phone);
        type(username,usaer_name);
        type(password,pass);
        type(confirmPassword,confirmPass);
    }
    // Click on the create user button
    public void clickCreateUser(){
        click(createUser);
    }
    public void scrollToSaveChangeButton(){
        scrollToElement((WebElement) saveChanges);
    }

    // Click on the save changes
    public void clickSaveChanges(){
        click(saveChanges);
    }
}
