package tests.LoginTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Listeners;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.Base_Test;
import utils.DataProviders;
@Listeners(utils.TestListener.class)

public class LoginTest extends Base_Test {

    private static final Logger log = LoggerFactory.getLogger(LoginTest.class);

    @Test(
            dataProvider = "loginTestData",
            dataProviderClass = DataProviders.class,
            priority = 1,
            description = "Verify that user can successfully log in with credentials"
    )
    public void verifyLoginFunctionality(String username, String password, String expected) {

        // Initialize Page Object
        LoginPage loginPage = new LoginPage(driver);

        // Step 1: Perform login

        // Log test data clearly in report
        test.info("===== TEST DATA =====");
        test.info("Username: " + username);
        test.info("Password: " + password);
        test.info("Expected Result: " + expected);
        loginPage.login(username, password);

        // Step 2: Click on the Continue button
        test.info("Click on the Continue button");
        loginPage.clickLoginButton();

        switch (expected) {
            case "Dashboard - Yukti Solutions":
                test.info("Verify the user is redirected to the dashboard");
                String actualDashboardTitle = driver.getTitle();
                test.info("Actual Title: " + actualDashboardTitle);
                Assert.assertTrue(actualDashboardTitle.contains(expected),"User was not redirected to the Dashboard page.");
                break;

            case "User name is required.":
                test.info("Verify the user is not redirected to the dashboard");
                String actualUsernameValidationText = loginPage.getUsernameValidationMsg();
                test.info("Actual Message: " + actualUsernameValidationText);
                Assert.assertTrue(actualUsernameValidationText.contains(expected),"User is redirected to the Dashboard page.");
                break;

            case "Password is required.":
                test.info("Verify the user is not redirected to the dashboard");
                String actualPasswordValidationText = loginPage.getPasswordValidationMsg();
                test.info("Actual Message: " + actualPasswordValidationText);
                Assert.assertTrue(actualPasswordValidationText.contains(expected),"User is redirected to the Dashboard page.");
                break;

            case "Your account is secure, please login - Yukti Solutions":
                test.info("Verify the user is not redirected to the dashboard");
                String actualTitle = driver.getTitle();
                test.info("Actual Title: " + actualTitle);
                Assert.assertTrue(actualTitle.contains(expected));
                break;

            default:
                test.warning("Invalid expected result provided: " + expected);
        }

    }

    @Test(priority = 2, description = "Verify navigation to Reset Password page from Login page")
    public void verifyResetPasswordNavigation() {

        // Initialize Page Object
        LoginPage loginPage = new LoginPage(driver);

        String expectedTitle = "Forgot";

        // Log test context
        test.info("===== TEST DATA =====");
        test.info("Action: Click Reset Password link");
        test.info("Expected Title Contains: " + expectedTitle);

        // Step 1: Click on 'Forgot Password' / 'Reset Password' link
        test.info("Clicking on Reset Password link");
        loginPage.clickResetPasswordLink();

        // Step 2: Validate navigation to Reset Password page
        test.info("Validating navigation to Reset Password page");

        String actualTitle = driver.getTitle();
        test.info("Actual Title: " + actualTitle);

        Assert.assertTrue(actualTitle.contains(expectedTitle),
                "Navigation failed: Reset Password page was not displayed.");
    }

    @Test(priority = 3, description = "Verify logout functionality from application")
    public void verifyLogoutFunctionality() {

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);

        String expectedLoginPageText = "You have been logged";

        // ===== TEST DATA =====
        test.info("===== TEST DATA =====");
        test.info("Username: " + username);
        test.info("Password: " + password.replaceAll(".", "*")); // masked
        test.info("Expected Result: User should be logged out and redirected to Login page");

        // Step 1: Login with valid credentials
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);


        test.info("Click on the Continue button");
        loginPage.clickLoginButton();

        // Step 2: Click on Logout button/link
        test.info("Clicking on Logout button");
        loginPage.logout();


        // Step 3: Validate user is redirected to Login page
        test.info("Validating redirection to Login page after logout");

        String actualTitleAfterLogout = driver.getTitle();
        test.info("Actual Title after logout: " + actualTitleAfterLogout);

        Assert.assertTrue(actualTitleAfterLogout.contains(expectedLoginPageText),
                "Logout failed: User is not redirected to Login page.");

        // Step 4: Verify session is invalidated (back button check)
        test.info("Verifying session invalidation using browser back button");
        driver.navigate().back();

        String actualTitleAfterBack = driver.getTitle();
        test.info("Actual Title after clicking back: " + actualTitleAfterBack);

        Assert.assertFalse(actualTitleAfterBack.contains(expectedLoginPageText),
                "Session still active: User can access protected page after logout.");
    }

    @Test(priority = 4, description = "Verifying the create link is redirected to the account creation page.")
    public void verifyCreateLinkRedirection() {

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);

        String expectedTitlePart = "A must-have account for every";

        // ===== TEST DATA =====
        test.info("===== TEST DATA =====");
        test.info("Action: Click Create Link");
        test.info("Expected Result: User should be redirected to Create Account page");
        test.info("Expected Title Contains: " + expectedTitlePart);

        // Step 1: Click on the Create link
        test.info("Click on the Create Link");
        loginPage.clickCreateLink();

        // Step 2: Validate redirection
        test.info("Validating user is redirected to Create Account page");

        String actualTitle = driver.getTitle();
        boolean isHeadingDisplayed = loginPage.isCreateAccountHeadindDisplayed();

        test.info("Actual Title: " + actualTitle);
        test.info("Is Create Account Heading Displayed: " + isHeadingDisplayed);

        Assert.assertTrue(
                actualTitle.contains(expectedTitlePart) || isHeadingDisplayed,
                "User is not redirected to the Create Account Page"
        );
    }
}

