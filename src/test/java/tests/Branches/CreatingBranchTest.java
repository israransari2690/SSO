package tests.Branches;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BranchesPage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.DataProviders;

public class CreatingBranchTest extends Base_Test {

    @Test(  dataProvider = "branchData",
            dataProviderClass = DataProviders.class,
            priority = 1,
            description = "Verify user can create a new branch successfully"
    )
    public void testCreateNewBranch(String name,String street, String city, String state,
                                    String postalCode,String country) {

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        BranchesPage branchesPage = new BranchesPage(driver);


        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Branches module
        test.info("Navigating to Branches page");
        dashboardPage.clickMenu("Branches");


        // Step 3: Click on Add New Branch
        test.info("Clicking on 'Add New Branch' button");
        branchesPage.fillBranchDetail(name,street,city,state,postalCode,country);

        //Step 4: Click on the Save changes
        branchesPage.clickSaveChanges();
    }
    @Test(priority = 2,description = "Verify that user cannot create a branch with empty mandatory fields")
    public void testCreateBranchWithEmptyFields() {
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

        // Step 3: Click on Add New Branch
        test.info("Clicking on 'Add New Branch' button");
        branchesPage.fillBranchDetail("","My Street","My City","My State","123456","India");

        //Step 4: Click on the Save changes
        branchesPage.clickSaveChanges();

        // Assert
        Assert.assertTrue(branchesPage.getValidationName().contains("The Name field is required."),
                "Validation message not displayed");

    }

}
