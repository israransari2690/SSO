package tests.DepartmentTest;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.DepartmentPage;
import pages.LoginPage;

public class DeleteDepartmentTest extends Base_Test {

    @Test(
            priority = 2,
            description = "Verify all departments are deleted one by one until grid is empty"
    )
    public void testDeleteAllDepartments() {

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        DepartmentPage departmentPage = new DepartmentPage(driver);

        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Departments
        test.info("Navigating to Departments page");
        dashboardPage.clickMenu("Departments");

        // Step 3: Delete departments one by one
        test.info("Deleting all departments one by one");

        departmentPage.deleteAllDepartment();

        // Validate the Count
        int count = departmentPage.getDepartmentCount();

        // Assert
        Assert.assertEquals(count, 0, "Records still exist after deleting the department");

        // Refresh the page
        driver.navigate().refresh();
    }
}
