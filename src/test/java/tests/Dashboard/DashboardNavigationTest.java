package tests.Dashboard;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

import java.util.LinkedHashMap;
import java.util.Map;

public class DashboardNavigationTest extends Base_Test {
    @Test(
            priority = 1,
            description = "Verify user can navigate to all dashboard menu items"
    )
    public void testDashboardNavigation() {

        // Initialize Page Object
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);


        // Step 1: Perform login
        test.info("Entering valid username and password");
        loginPage.login(username, password);

        // Menu names and expected titles
        Map<String, String> menuLinks = new LinkedHashMap<>();
        menuLinks.put("Home", "Dashboard");
        menuLinks.put("Branches","Branches");
        menuLinks.put("Departments","Departments");
        menuLinks.put("Team","Teams");
        menuLinks.put("Support","Support");
        menuLinks.put("Renewals","Renewals");
        menuLinks.put("Invoices","Invoices");

        for (Map.Entry<String,String> entry : menuLinks.entrySet()){
            String menuName = entry.getKey();

            String expectedTitle = entry.getValue();
            test.info("Clicking on menu: " + menuName);

            dashboardPage.clickMenu(menuName);
            String actualTitle = driver.getTitle();

            Assert.assertTrue(
                    actualTitle.contains(expectedTitle),
                    "Page title mismatch for menu: " + menuName + ". Expected: " + expectedTitle + ", Actual: " + actualTitle
            );

            test.info(menuName + " page title verified successfully");

            //driver.navigate().back();
        }
    }
}