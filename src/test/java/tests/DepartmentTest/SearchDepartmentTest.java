package tests.DepartmentTest;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.DepartmentPage;
import pages.LoginPage;
import utils.DataProviders;

public class SearchDepartmentTest extends Base_Test {

    @Test(  dataProvider = "validDepartmentData",
            dataProviderClass = DataProviders.class,
            priority = 1,
            description = "Verify department search functionality"
    )
    public void testSearchDepartment(String deptName,String deptDesc) {

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        DepartmentPage departmentPage = new DepartmentPage(driver);

        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Departments
        test.info("Navigating to Departments page");
        dashboardPage.clickMenu("Departments");

        // Step 3: Search Department
        test.info("Searching for department: " + deptName);
        departmentPage.searchDepartment(deptName);

        // Step 4: Verify search result
        test.info("Verifying search result");
        Assert.assertTrue(
                departmentPage.isDepartmentPresent(deptName),
                "Searched department not found in results"
        );
    }

    @Test(
            priority = 2,
            description = "Verify search shows no results for non-existing department"
    )
    public void testSearchDepartment_NoRecordsFound() {

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        DepartmentPage departmentPage = new DepartmentPage(driver);

        String invalidDeptName = "XYZ_Invalid_Dept_123";

        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Departments
        test.info("Navigating to Departments page");
        dashboardPage.clickMenu("Departments");

        // Step 3: Search with invalid department name
        test.info("Searching for non-existing department: " + invalidDeptName);
        departmentPage.searchDepartment(invalidDeptName);

        // Step 4: Verify "No records found"
        test.info("Verifying no records message");
        Assert.assertFalse(
                departmentPage.isDepartmentPresent(invalidDeptName),
                "Expected 'No records found' message is not displayed"
        );
    }
}
