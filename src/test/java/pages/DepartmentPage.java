package pages;

import base.BasePage;
import org.bouncycastle.tsp.TSPUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class DepartmentPage extends BasePage {

    // Constructor
    public DepartmentPage(WebDriver driver){
        super(driver);
    }

    // Locators
    private By addNewDept = By.xpath("//a[@href='#editDepartment']");
    private By departmentField = By.xpath("//input[@placeholder='Enter department name.']");
    private By descField = By.id("Description");
    private By activeCheckbox = By.id("Active");
    private By saveChangesBtn  = By.xpath("//button[text()='Save Changes']");
    private By records = By.xpath("//table/tbody/tr");
    private By depatmentValidationMessage = By.xpath("//span[@id='Name_validationMessage']");
    private By departmentRows = By.xpath("//tr//td//a");
    private By deleteBtn = By.name("delete");
    private By searchBox = By.xpath("//input[@placeholder='Search...']");
    private By dept_rec = By.xpath("//tr//td//a");
    private By refreshBtn = By.xpath("//span[@class='k-icon k-svg-icon k-svg-i-arrow-rotate-cw k-button-icon']//*[name()='svg']");

    // Action Method
    public void fillDeptDetail(String deptname, String deptDesc){
        click(addNewDept);
        type(departmentField,deptname);
        type(descField,deptDesc);
        selectCheckbox(activeCheckbox);
    }

    // Delete all Department
    public void deleteAllDepartment(){

        while (true){
            List<WebElement> rows = driver.findElements(By.xpath("//tbody//tr"));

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
            deleteItem(deleteBtn);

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

    // Click Save changes
    public void clickSaveChanges(){
        click(saveChangesBtn);
    }

    public String getCreatedRecord(){
        return getText(records);
    }

    public String getValidationMessage(){
        return getText(depatmentValidationMessage);
    }

    public int getDepartmentCount() {
        List<WebElement> rows = driver.findElements(By.xpath("//tbody"));
        if (rows.size() == 1) {return 0;}
        return rows.size();
    }

    // Enter the department
    public void searchDepartment(String deptName) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(deptName);
    }

    public boolean isDepartmentPresent(String deptName) {
        List<WebElement> departments = driver.findElements(departmentRows);

        for (WebElement dept : departments) {
            String actualDeptName = dept.getText();
            if (actualDeptName.equalsIgnoreCase(deptName)) {
                return true;
            }
        }
        return false;
    }

    // Get the count of rows
    public int getGridRecordCount(){
        return driver.findElements(By.xpath("//tr//td//a")).size();
    }

    // Click to refresh the grid
    public void clickRefresh(){
        click(refreshBtn);
    }
}
