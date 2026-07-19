package pages;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class DashboardPage extends BasePage {

    // Constructor
    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void clickMenu(String menuName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[normalize-space()='" +menuName+ "']"))).click();
    }
}
