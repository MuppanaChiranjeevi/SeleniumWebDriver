package videos46;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SeleniumExtentReportTest {
    private WebDriver driver;
    private static ExtentReports extent;
    private static ExtentTest test;
    private static ExtentSparkReporter spark;

    @BeforeClass
    public void setUp() {
        // Initialize Extent Reports
        extent = new ExtentReports();
        spark = new ExtentSparkReporter(System.getProperty("user.dir")+"\\ExtentReports\\ExtentReport.html");
        extent.attachReporter(spark);

        // Initialize WebDriver
        driver = new ChromeDriver();
    }

    @Test
    public void testGoogleSearch() {
        // Create a test case in the report
        test = extent.createTest("Google Search Test", "Test to verify Google search functionality");

        try {
            driver.get("https://www.google.com");
            test.log(Status.INFO, "Navigated to Google homepage");

            // Simulate a test step
            if (driver.getTitle().contains("Google")) {
                test.log(Status.PASS, "Verified page title contains 'Google'");
            } else {
                test.log(Status.FAIL, "Page title does not contain 'Google'");
            }
        } catch (Exception e) {
            test.log(Status.FAIL, "Test failed with exception: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        // Flush the report to write results to the file
        extent.flush();
        driver.quit();
    }
}