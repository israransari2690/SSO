package pages;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class BranchesPage extends BasePage {

    // Constructor
    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private By branchIcon = By.xpath("//span[text()='Branches']");
    private By addBranch = By.xpath("//a[@id='addnew']");
    private By nameField = By.id("Name");
    private By streetField = By.id("Street");

    private By cityField = By.id("City");
    private By stateField = By.id("State");

    private By postalCodeField = By.id("PostalCode");
    private By selectCountry = By.xpath("//select[@id='Country']");
    private By selectCheckbox = By.xpath("//label[normalize-space()='This branch is active.']");
    private By saveChange = By.xpath("//button[@class='btn btn-primary']");
    private By validationMsg = By.id("Name_validationMessage");
    private By searchField = By.xpath("//input[@placeholder='Search...']");
    private By selectAllCheckbox = By.xpath("//input[@aria-label='Select all rows']");
    private By deleteBtn = By.id("delete");
    private By alertMessage = By.xpath("//div[@data-role='alert']");
    private By refreshBtn = By.xpath("//span[@class='k-icon k-svg-icon k-svg-i-arrow-rotate-cw k-button-icon']//*[name()='svg']");

    // Fill the Branch Detail
    public void fillBranchDetail(String name, String street, String city, String state, String postalCode,String country){
        click(addBranch);
        type(nameField,name);
        type(streetField,street);
        type(cityField,city);
        type(stateField,state);
        type(postalCodeField,postalCode);
        selectDropdownByText(selectCountry,country);
        selectCheckbox(selectCheckbox);
    }

    // Click on Save Changes
    public void clickSaveChanges(){
        click(saveChange);
    }

    public String getValidationName(){
        return getText(validationMsg);
    }

    public void enterSearchResult(String branchName){
        search(searchField,branchName);
    }

    public String getSearchResult(String searchResult) {
       return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[normalize-space()='" +searchResult+ "']"))).getText();
    }

    public int getSearchResultCount() {
        List<WebElement> rows = driver.findElements(By.xpath("//tbody"));
        if (rows.size() == 1) {return 0;}
        return rows.size();
    }

    // click to delete button
    public void clickDeleteBtn(){
        deleteItem(deleteBtn);
    }

    // Delete all branches
    public void deleteAllBranchesUntilGridEmpty() {
        while(true){
            List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

            // Stop when grid is empty
            if (rows.size()==0){
                System.out.println("All branches deleted. Grid is empty.");
                break;
            }

            // Step 1: Select first row checkbox
            WebElement firstRow = rows.get(0);
            WebElement checkbox = firstRow.findElement(By.xpath(".//input[@type='checkbox']"));
            checkbox.click();

            // Click on the delete button
            clickDeleteBtn();

            // Step 3: Handle alert popup
            try {
                wait.until(ExpectedConditions.alertIsPresent());
                Alert alert = driver.switchTo().alert();
                alert.accept();
            } catch (TimeoutException e) {
                System.out.println("No alert appeared after delete click.");
            }
            // Step 4: Wait for grid refresh (row removal)
            wait.until(ExpectedConditions.stalenessOf(firstRow));
        }
    }

    // Get alert message
    public String getAlertMessage(){
        return getText(alertMessage);
    }

    // Getting the Branch Count
    public int getGridRecordCount(){
        return driver.findElements(By.xpath("//tr//td//a")).size();
    }

    // Click the refresh button
    public void clickRefresh(){
        click(refreshBtn);
    }
}
