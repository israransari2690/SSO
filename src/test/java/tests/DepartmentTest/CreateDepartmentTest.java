package tests.DepartmentTest;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.BranchesPage;
import pages.DashboardPage;
import pages.DepartmentPage;
import pages.LoginPage;
import utils.DataProviders;

public class CreateDepartmentTest extends Base_Test {
    @Test(
            dataProvider = "validDepartmentData",
            dataProviderClass = DataProviders.class,
            priority = 1,
            description = "Verify department is successfully created with valid inputs"
    )
    public void testCreateDepartment_Valid(String deptName, String deptDesc) {
        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        DepartmentPage departmentPage = new DepartmentPage(driver);

        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Departments module
        test.info("Navigating to Departments page");
        dashboardPage.clickMenu("Departments");

        // Step 3: Click on Add New Department
        test.info("Clicking on 'Add New Department' button");

        departmentPage.fillDeptDetail(deptName,deptDesc);
        departmentPage.clickSaveChanges();
    }

    @Test(
            dataProvider = "departmentData",
            dataProviderClass = DataProviders.class,
            priority = 2,
            description = "Verify the depart creation with empty & blanks fields"
    )
    public void testEmptyAndBlankDepartment(String dept_name,String dept_Desc){

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        DepartmentPage departmentPage = new DepartmentPage(driver);

        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Branches module
        test.info("Navigating to Branches page");
        dashboardPage.clickMenu("Departments");

        // Step 3: Click on Add New Department
        test.info("Clicking on 'Add New Department");

        departmentPage.fillDeptDetail(dept_name,dept_Desc);
        departmentPage.clickSaveChanges();
    }
}
