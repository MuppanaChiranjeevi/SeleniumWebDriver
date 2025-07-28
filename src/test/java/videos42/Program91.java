package videos42;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Program91 {
	/*
	 * TestNG is a testing framework inspired by JUnit and NUnit but designed to be more powerful and flexible. 
	 * It is primarily used for testing Java applications.
	 * TestNG stands for Test Next Generation.
	 * It's designed specifically for Java applications, making it a natural choice for Java developers and testers
	 * ✅ Key Features of TestNG:
			Annotations – Uses simple and powerful annotations like @Test, @BeforeMethod, @AfterClass, etc.
			Test Configuration – Easy configuration of test setup and teardown.
			Parallel Execution – Allows parallel test execution to save time.
			Data-driven Testing – Supports parameterization via @DataProvider.
			Test Grouping – Group test methods and run subsets of them.	
			Flexible Test Suite – Uses XML files to define test suites and manage execution.
			Built-in Reports – Generates HTML and XML reports after execution.
			TestNG integrates seamlessly with popular build tools like Maven and Gradle, and major Java IDEs like Eclipse, IntelliJ IDEA, and NetBeans.
			TestNG provides a rich set of assertion methods (Assert.assertEquals(), Assert.assertTrue(), etc.) to validate test outcomes.
		📦 Common Use Cases:
			Unit testing
			Functional testing
			Integration testing
			Automated regression testing (often used with Selenium)
		Note:
		In testNG, we do not use main method. Instead, TestNG uses annotations to create test methods in class and every method is created with @Test annotation.
		TestNG methods do not return anything.
	 */
	/*
	 * @Test --> Marks a method as a test case.
	 * @BeforeMethod / @AfterMethod --> Runs before / after each @Test method in the class.
	 * @BeforeClass / @AfterClass --> Runs once before / after all test methods in the current class.
	 * @BeforeTest / @AfterTest --> Runs before / after any <test> defined in the TestNG XML file.
	 * @BeforeSuite / @AfterSuite --> Runs once before / after the entire test suite (all tests in the XML file).
	 * @BeforeGroups / @AfterGroups --> Runs before / after test methods that belong to a specified group.
	 * @DataProvider --> Supplies data to a test method for data-driven testing.
	 * @Parameters --> Pass parameters from the TestNG XML file to test methods.
	 * 
	 */

	@BeforeMethod
	public void setUp() {
	    System.out.println("Before each test method");
	}
		
	@Test
	public void testMethod() {
	    System.out.println("Running test");
	}
	
	@AfterMethod
	public void tearDown() {
	    System.out.println("After each test method");
	}

}
