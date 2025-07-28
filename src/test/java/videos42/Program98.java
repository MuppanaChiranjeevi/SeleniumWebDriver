package videos42;

import org.testng.annotations.Test;

public class Program98 {
	/*
	 * Yes, TestNG executes only methods that are marked with specific annotations provided by the TestNG framework. 
	 * Without an annotation, TestNG will not recognize the method as part of the test life cycle.
	 */
	@Test(priority = 3)
	public void logout() {
		System.out.println("Logout from Application........");
	}
	
	public void openApp() {
		System.out.println("Opening Application........");
	}
	@Test(priority = 2)
	public void login() {
		System.out.println("Login to Application........");
	}
}
