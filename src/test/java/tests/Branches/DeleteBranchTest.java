package tests.Branches;

import base.Base_Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BranchesPage;
import pages.DashboardPage;
import pages.LoginPage;

public class DeleteBranchTest extends Base_Test {
    @Test(
            priority = 1,
            description = "Verify user can delete all branch records from all pages"
    )
    public void testDeleteAllBranches() {

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        BranchesPage branchesPage = new BranchesPage(driver);

        // Login
        loginPage.login(username, password);

        // Step 2: Navigate to Branches module
        dashboardPage.clickMenu("Branches");

        // Delete all
        branchesPage.deleteAllBranchesUntilGridEmpty();

        // Validate the Count
        int count = branchesPage.getSearchResultCount();

        // Assert
        Assert.assertEquals(count, 0, "Records still exist after deleting all branches");

        // Refresh the page
        driver.navigate().refresh();
    }

    @Test(
            priority = 2,
            description = "Verify delete action without selecting any branch record"
    )
    public void testDeleteWithoutSelection() {

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        BranchesPage branchesPage = new BranchesPage(driver);

        // Login
        loginPage.login(username, password);

        // Navigate to Branches module
        dashboardPage.clickMenu("Branches");

        // Click delete without selecting any checkbox
        WebElement deleteBtn = driver.findElement(By.id("delete"));
        deleteBtn.click();

        String alertMsg = branchesPage.getAlertMessage();

        // Assert
        Assert.assertTrue(alertMsg.equalsIgnoreCase("Make a selection first."),"Expected validation alert message not displayed");
    }
}
