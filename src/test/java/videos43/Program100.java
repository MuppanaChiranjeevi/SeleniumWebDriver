package videos43;

import org.testng.annotations.Test;

public class Program100 {
	/*
	 * @Test ---> Marks a method as a test case
	 * Attributes:
		description: Provides a description of the test.
		groups: Assigns the test to one or more groups (e.g., "smoke", "regression").
		priority: Sets the order of execution (lower value = higher priority).
		enabled: Enables or disables the test (true by default).
		dependsOnMethods or dependsOnGroups: Specifies dependencies on other methods or groups.
		
	 * @BeforeMethod -->The annotated method will run before each @Test method in the same class.
	 * Usage: Typically used to set up preconditions like launching a browser, logging in, initializing test data, etc.
	 *
	 * @AfterMethod --> The annotated method will run after each @Test method in the same class.
	 * Usage: Used for cleanup tasks like closing the browser, clearing cookies, logging out, etc.
	 * 
	 * @BeforeClass --> The annotated method will run once before the first test method in the current class
	 * Usage: Ideal for setting up expensive resources (like opening a database connection) that are needed for all test methods in the class.
	 * 
	 * @AfterClass --> The annotated method will run after all the test methods in the current class.
	 * Usage: Typically used for resource cleanup like closing database connections or file streams.
	 * 
	 * @BeforeTest --> The annotated method will run before any test method in a test tag defined in the testng.xml file.
	 * Usage: Typically used for setting up common test data or initializing global variables before the tests in the test tag run.
	 * 
	 * @AfterTest --> The annotated method will run after all test methods in a test tag defined in the testng.xml file.
	 * Usage: Typically used for cleanup after tests in the test tag run.
	 * 
	 * @BeforeSuite --> The annotated method will run once before the entire test suite is executed.
	 * Usage: You can set up global configurations that are required before any tests are run.
	 * 
	 * @AfterSuite --> The annotated method will run once after the entire test suite is finished.
	 * Usage: This is where you can clean up after the entire test suite execution, such as shutting down services or reporting results.
	 * 
	 * @DataProvider --> Supplies data to a test method for data-driven testing.It helps run the same test with different sets of input data.
	 * Usage: This annotation marks a method as a data provider. The method returns a 2D Object array where each row will be used as parameters for the test method.
	 * 
	 * @BeforeGroups: The annotated method will run before the first @Test method of a specified group.
	 * @AfterGroups: The annotated method will run after all @Test methods of a specified group have completed.
	 * 
	 * @Enabled / @Disabled --> Used to enable or disable specific tests or methods.
	 * Usage: If you want to temporarily disable certain tests without removing them, you can use @Enabled(false).
	 * 
	 * @Parameters --> Used to pass parameters to a test method from the TestNG XML configuration file.
	 * 
	 * @Factory --> Marks a method as a factory that returns an array of objects (test class instances) to be executed as tests.
	 * 
	 * @Listeners -->Allows you to attach listeners to the test suite for event handling, such as logging, reporting, or taking actions during test execution.
	 * 
	 * 
	 * Summary of Execution Flow:
	 * @BeforeSuite → @BeforeTest → @BeforeClass → @BeforeGroups (if applicable) → @BeforeMethod → @Test → @AfterMethod → @AfterGroups (if applicable) → @AfterClass → @AfterTest → @AfterSuite
	 * 
	 */

	
	@Test(description = "Login Test", groups = {"smoke"}, priority = 1)
	public void loginTest() {
	    System.out.println("Executing Login Test");
	}

	@Test(enabled = false) // by default true
	public void skippedTest() {
	    System.out.println("This won't run.");
	}

	@Test(dependsOnMethods = "loginTest")
	public void dashboardTest() {
	    System.out.println("Dashboard loaded after login.");
	}


}
