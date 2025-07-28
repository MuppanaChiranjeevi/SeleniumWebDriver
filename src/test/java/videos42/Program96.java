package videos42;

import org.testng.annotations.Test;

public class Program96 {
	/*
	 * When two or more test methods in TestNG have the same priority,
	 * TestNG does not guarantee the execution order among those methods.
	 * If two methods have the same priority, TestNG will decide the order arbitrarily.
	 */

	@Test(priority = 2)
	public void logout() {
		System.out.println("Logout from Application........");
	}
	
	@Test
	public void openApp() {
		System.out.println("Opening Application........");
	}
	@Test(priority = 2)
	public void login() {
		System.out.println("Login to Application........");
	}

}
