package tests.DepartmentTest;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.DepartmentPage;
import pages.LoginPage;

public class RefreshDepartmentTest extends Base_Test {

    @Test(description = "Verify that department records are visible after refreshing the grid")
    public void testDepartmentGridRefreshRetainsRecords() {

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        DepartmentPage departmentsPage = new DepartmentPage(driver);

        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Departments page
        test.info("Navigating to Departments page");
        dashboardPage.clickMenu("Departments");

        // Step 3: Capture record count before refresh
        test.info("Capturing record count before refresh");
        int recordCountBefore = departmentsPage.getGridRecordCount();

        // Step 4: Refresh the grid
        test.info("Refreshing the grid");
        departmentsPage.clickRefresh();

        // Step 5: Capture record count after refresh
        test.info("Capturing record count after refresh");
        int recordCountAfter = departmentsPage.getGridRecordCount();

        // Assert
        Assert.assertTrue(recordCountAfter > 0, "No department records found after refresh");
        Assert.assertEquals(recordCountAfter, recordCountBefore, "Department record count mismatch after refresh");
    }
}
