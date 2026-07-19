package tests.Branches;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.BranchesPage;
import pages.DashboardPage;
import pages.LoginPage;
import utils.DataProviders;

public class BranchSearchTest extends Base_Test {

    @Test(  dataProvider = "validBranchSearchData",
            dataProviderClass = DataProviders.class,
            priority = 1,
            description = "Verify user can search branch by valid name"
    )
    public void testSearchBranchByValidName(String input, String expected) {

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

        // Step 3: Enter the input in search box
        branchesPage.enterSearchResult(input);

        // Step 4: Get the search result
        String searchResult = branchesPage.getSearchResult(expected);

        // Step 5: Verification
        test.info("Verifying search result");

        Assert.assertTrue(searchResult.contains(expected),"Result is not matched");
    }

    @Test(
            priority = 2,
            description = "Verify search with non-existing branch name"
    )
    public void testSearchBranchWithInvalidName() {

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

        // Step 3: Search with invalid / non-existing branch
        String invalidBranch = "XYZ123Invalid";
        branchesPage.enterSearchResult(invalidBranch);

        // Step 4: Verification
        int resultCount  = branchesPage.getSearchResultCount();
        Assert.assertEquals(resultCount, 0, "Expected no records, but some records are displayed");
    }
}
