package videos43;

import org.testng.annotations.*;

public class Program101 {
	/*
	 * ===========================================
	 * TestNG Annotations Summary
	 * ===========================================
	 *
	 * @Test:
	 *   - Marks a method as a test case.
	 *   - Attributes:
	 *       - description: Description of the test case.
	 *       - groups: Groups this test belongs to (e.g., "smoke", "regression").
	 *       - priority: Order of execution (lower = higher priority).
	 *       - enabled: true/false to run or skip the test.
	 *       - dependsOnMethods / dependsOnGroups: Set method/group dependencies.
	 *
	 * ----------------------------
	 * Lifecycle Annotations:
	 * ----------------------------
	 *
	 * @BeforeSuite     → Runs once before the entire suite.
	 * @AfterSuite      → Runs once after the entire suite.
	 *
	 * @BeforeTest      → Runs before any test in a <test> tag (testng.xml).
	 * @AfterTest       → Runs after all tests in a <test> tag.
	 *
	 * @BeforeClass     → Runs once before the first @Test method in the class.
	 * @AfterClass      → Runs after all @Test methods in the class.
	 *
	 * @BeforeMethod    → Runs before each @Test method.
	 * @AfterMethod     → Runs after each @Test method.
	 *
	 * @BeforeGroups    → Runs before the first method in a specified group.
	 * @AfterGroups     → Runs after all methods in a specified group.
	 *
	 * ----------------------------
	 * Data & Parameterization:
	 * ----------------------------
	 *
	 * @DataProvider    → Supplies data for data-driven testing. Returns Object[][].
	 * @Parameters      → Injects parameters from testng.xml into test methods.
	 * @Factory         → Creates dynamic instances of test classes.
	 *
	 * ----------------------------
	 * Miscellaneous:
	 * ----------------------------
	 *
	 * @Listeners       → Attach listeners for logging, reporting, etc.
	 * enabled = false  → Disables a test method without removing it.
	 *
	 * ----------------------------
	 * Execution Flow:
	 * ----------------------------
	 * @BeforeSuite → @BeforeTest → @BeforeClass → @BeforeGroups (if any) → 
	 * @BeforeMethod → @Test → @AfterMethod → 
	 * @AfterGroups (if any)→ @AfterClass → @AfterTest → @AfterSuite
	 *
	 */
	@Test(description = "Login test", priority = 1, groups = {"smoke"})
	public void testLogin() {
	    System.out.println("Testing login functionality");
	}
	@Test(description = "Dashboard test", priority = 2, groups = {"Regression"})
	public void testDashboard() {
	    System.out.println("Testing Dashboard functionality");
	}
	@Test(description = "Logout test", priority = 3, groups = {"Sanity"})
	public void testLogout() {
	    System.out.println("Testing logout functionality");
	}
	@BeforeSuite
	public void beforeSuite() {
	    System.out.println("Before Suite");
	}

	@AfterSuite
	public void afterSuite() {
	    System.out.println("After Suite");
	}

	@BeforeTest
	public void beforeTest() {
	    System.out.println("Before Test");
	}

	@AfterTest
	public void afterTest() {
	    System.out.println("After Test");
	}

	@BeforeClass
	public void beforeClass() {
	    System.out.println("Before Class");
	}

	@AfterClass
	public void afterClass() {
	    System.out.println("After Class");
	}

	@BeforeMethod
	public void beforeMethod() {
	    System.out.println("Before Method");
	}

	@AfterMethod
	public void afterMethod() {
	    System.out.println("After Method");
	}


}
