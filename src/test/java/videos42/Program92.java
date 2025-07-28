package videos42;

import org.testng.annotations.Test;

public class Program92 {
	/*
	 *  Why No main() Method in TestNG?
			TestNG manages test execution using its framework, not through the JVM’s main() method.
			TestNG uses Java reflection to discover test methods annotated with @Test, @BeforeMethod, etc.
			Tests are typically run via:
			An IDE like Eclipse or IntelliJ (right-click → Run as TestNG test)
			A build tool like Maven/Gradle
			A TestNG XML suite file
	 */
	
	@Test
	public void openApp() {
		System.out.println("Opening Application........");
	}
	@Test
	public void login() {
		System.out.println("Login to Application........");
	}
	@Test
	public void logout() {
		System.out.println("Logout from Application........");
	}
	
	// TestNg executes the test methods in alphabetical order
	// If no priority or dependencies are set, TestNG tends to execute methods in alphabetical order, but this is not a rule 


}
