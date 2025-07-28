package videos46;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(videos46.ExtentReportManager.class)
public class Program126 {
	/*
	 * TestNG listeners are interfaces in the TestNG framework that allow you to customize and 
	 * extend the default behavior of TestNG during test execution.
	 * Think of them as "event handlers" for your tests.
	 * They "listen" to specific events that occur during the test lifecycle (like a test starting, succeeding, failing, or being skipped)
	 * and allow you to define custom actions when those events occur.
	 * 
	 * Why Use TestNG Listeners?
	 * ✅ Enhanced Reporting – Generate more detailed or custom test reports.
	 * 📝 Logging – Automatically log test activity and results.
	 * 🔁 Retry Mechanism – Retry failed tests automatically using IRetryAnalyzer.
	 * 🧪 Test Management – Enable/disable tests dynamically.
	 * 📊 Data Manipulation – Modify data before or after test runs.
	 * ♻️ Resource Management – Initialize or clean up resources.
	 * 🚀 CI/CD Integration – Hook into test events for automation pipelines.
	 * 
	 * Types of TestNG Listeners
	 * ITestListener:Listens to test method events (@Test) – onTestStart, onTestSuccess, onTestFailure, etc.
	 * ISuiteListener:Listens to suite-level events (defined in TestNG XML) – onStart, onFinish of the suite.
	 * IInvokedMethodListener:Monitors events related to method invocation (before and after a method is invoked).
	 * IConfigurationListener:Monitors configuration methods (e.g., @BeforeSuite, @AfterTest).
	 * IReporter:Used to generate custom reports after test execution.
	 * IAnnotationTransformer:Dynamically modifies TestNG annotations at runtime (e.g., enable/disable tests dynamically).
	 * IMethodInterceptor:Controls the order of test method execution.
	 * IRetryAnalyzer:Provides logic to retry failed tests a defined number of times.
	 * 
	 * ITestListener:
		Methods:
		onTestStart(ITestResult result): Invoked when a test method starts.
		onTestSuccess(ITestResult result): Invoked when a test passes.
		onTestFailure(ITestResult result): Invoked when a test fails.
		onTestSkipped(ITestResult result): Invoked when a test is skipped.
		onTestFailedButWithinSuccessPercentage(ITestResult result): Invoked when a test fails but is within the success percentage (used with @Test(successPercentage)).
		onStart(ITestContext context): Invoked when the test class starts.
		onFinish(ITestContext context): Invoked when the test class finishes.
		Use Case: Logging test status, capturing screenshots on failure, or sending notifications.
		
		ISuiteListener:
		Methods:
		onStart(ISuite suite): Invoked before the suite starts.
		onFinish(ISuite suite): Invoked after the suite completes.
		Use Case: Setting up suite-level resources (e.g., database connections) or generating suite-level reports.
	 * 
	 * 
	 */
	    WebDriver driver;

	    @BeforeClass
	    public void setup() throws InterruptedException {
	        // Initialize WebDriver (e.g., ChromeDriver)
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        Thread.sleep(5000);
	        ExtentReportManager.setDriver(driver);
	    }

	    @Test(priority = 1)
	    public void testLogo() {
	        Assert.assertTrue(driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed());
	    }

	    @Test(priority = 2)
	    public void testURL() {
	        Assert.assertEquals(driver.getCurrentUrl(), "https://opensource-demo.orangehrmlive.com/");
	    }

	    @Test(priority = 3, dependsOnMethods = "testURL")
	    public void testTitle() {
	        Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();  // Close the WebDriver
	    }
	}
