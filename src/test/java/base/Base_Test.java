package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.ConfigReader;
import utils.ExtentManager;
import utils.ScreenshotUtil;

import java.lang.reflect.Method;
import java.time.Duration;

public class Base_Test {

    protected String baseUrl = ConfigReader.getProperty("baseUrl");
    protected String username = ConfigReader.getProperty("username");
    protected String password = ConfigReader.getProperty("password");

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeClass
    public void initialSetUp() {
        System.out.println("=== Test Execution Started ===");
        extent = ExtentManager.getInstance();
    }

    @BeforeMethod
    public void setUp(Method method) {

        //Configure ChromeOptions for headless execution
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");

        // Initialize WebDriver
        driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // Set explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Create test entry in report
        test = extent.createTest(method.getName());

        // Navigate to base URL
        driver.get(baseUrl);

    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());
            test.fail(result.getThrowable(),
                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        }
        else {
            test.skip("Test Skipped");
        }
        // Browser close after each @Test
        if (driver != null) {
           driver.quit();
        }
    }
    @AfterClass
    public void endUp() {
        System.out.println("=== Test Execution Finished ===");
        extent.flush();
    }
}