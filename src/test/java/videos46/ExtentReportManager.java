package videos46;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

    public static ExtentSparkReporter sparkReporter;
    public static ExtentReports extent;
    public static ExtentTest test;
    private static WebDriver driver;  // WebDriver instance to capture screenshots
    
    // Method to set WebDriver (ensure you have access to the WebDriver instance)
    public static void setDriver(WebDriver driver2) {
        driver = driver2;
    }
    @Override
    public void onStart(ITestContext context) {
        sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "\\ExtentReports\\report.html");
        sparkReporter.config().setReportName("Selenium Test Report");
        sparkReporter.config().setDocumentTitle("Automation Test Results");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        // Add system information
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Browser", "Chrome");
        extent.setSystemInfo("Tester", "Chiranjeevi");
        extent.setSystemInfo("Environment", "QA");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.PASS, "Test Case Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.FAIL, "Test Case Failed: " + result.getName());
        test.log(Status.INFO, "Exception is: " + result.getThrowable());
        
        // Capture screenshot on failure
        String screenshotPath = captureScreenshot(result.getName());
        if (screenshotPath != null) {
            try {
                // Attach screenshot to the report
                test.fail("Test Failed", MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
            } catch (Exception e) {
                test.fail("Unable to capture screenshot: " + e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getName());
        test.log(Status.SKIP, "Test Case Skipped: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        // Flush the report to write results to the file
        extent.flush();
    }

    // Method to capture screenshot and return the path
    private String captureScreenshot(String testName) {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String screenshotPath = System.getProperty("user.dir") + "\\ExtentReports\\Screenshots\\" + testName + ".png";

        File destination = new File(screenshotPath);
        try {
            // Save the screenshot to the defined path
            FileUtils.copyFile(screenshot, destination);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return screenshotPath;
    }

   
}
