package tests.Branches;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BranchesPage;
import pages.DashboardPage;
import pages.LoginPage;

public class RefreshBranchTest extends Base_Test {
    @Test(description = "Verify that records are visible after refreshing the grid")
    public void testGridRefreshRetainsRecords() {

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        BranchesPage branchesPage = new BranchesPage(driver);

        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Branches page
        test.info("Navigating to Branches page");
        dashboardPage.clickMenu("Branches");

        // Step 3: Capture record count before refresh
        test.info("Capturing record count before refresh");
        int recordCountBefore = branchesPage.getGridRecordCount();

        // Step 4: Refresh the grid
        test.info("Refreshing the grid");
        branchesPage.clickRefresh();

        // Step 5: Capture record count after refresh
        test.info("Capturing record count after refresh");
        int recordCountAfter = branchesPage.getGridRecordCount();

        // Assert
        Assert.assertTrue(recordCountAfter > 0, "No records found after refresh");
        Assert.assertEquals(recordCountAfter, recordCountBefore, "Record count mismatch after refresh");

    }
}
