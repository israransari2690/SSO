package tests.LoginTest;

import base.Base_Test;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ResetPasswordPage;
import utils.DataProviders;

public class ResetPasswordTest extends Base_Test {

    @Test(  dataProvider = "forgotPasswordData", dataProviderClass = DataProviders.class,
            priority = 1,
            description = "Verify that user can initiate password reset with a valid email"
    )
    public void testValidResetPassword(String email, String type) {

        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        ResetPasswordPage resetPasswordPage = new ResetPasswordPage(driver);

        // Step 1: Click on Forgot Password link
        test.info("Clicking on 'Forgot Password' link");
        loginPage.clickResetPasswordLink();

        test.info("Entering registered email: " + email);
        resetPasswordPage.enterEmail(email);

        // Step 3: Click Continue button
        test.info("Clicking on Continue button");
        resetPasswordPage.clickContinue();

        switch (type) {
            case "OTP Verification":
                Assert.assertTrue(driver.getTitle().contains("OTP"));
                break;

            case "Error":
                Assert.assertTrue(driver.getTitle().contains("Error"));
                break;
            case "The Email field is required.":
               Assert.assertTrue(resetPasswordPage.getEmailValidationMessage().contains("The Email field is required."));
        }
    }
}