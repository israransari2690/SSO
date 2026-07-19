package tests.Team;

import base.Base_Test;
import org.testng.annotations.Test;
import pages.BranchesPage;
import pages.DashboardPage;
import pages.LoginPage;
import pages.TeamPage;

public class CreateTeamTest extends Base_Test {

    @Test
    public void testCreateMember(){
        // Initialize Page Objects
        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        TeamPage teamPage = new TeamPage(driver);

        // Step 1: Login
        test.info("Logging in with valid credentials");
        loginPage.login(username, password);

        // Step 2: Navigate to Branches module
        test.info("Navigating to Team page");
        dashboardPage.clickMenu("Team");

        //Step 3: Click on the Add New button
        test.info("Click on the Add New Button");
        teamPage.clickAddNewBtn();

        // Step 4: Filling the team detail
        test.info("Filling the Team member detail");
        teamPage.fillTeamDetail("Amar","Saxena","amarsaxena@gmail.com","1234567890",
                "amar100","Yspl2009@","Yspl2009@");

        //Step 5 : Click the Create User button
        teamPage.clickCreateUser();

        // Scroll to the Save changes Element
        teamPage.scrollToSaveChangeButton();


    }

}
