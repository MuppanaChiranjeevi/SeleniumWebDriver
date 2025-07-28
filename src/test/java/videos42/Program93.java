package videos42;

import org.testng.annotations.Test;

public class Program93 {
	/*
	 * In TestNG, the priority attribute is used to control the order of test execution.
	 * By default, TestNG does not guarantee the order of test execution, but with the priority attribute, you can specify the sequence.
	 * 
	 * Key Points
	 * Lower priority value means higher precedence.
	 * Order of methods is not considered in TestNG by default.
	 * If two methods have the same priority, TestNG will decide the order arbitrarily.
	 * The default value of priority is 0 if not specified. 
	 * TestNG allows negative values for priority.
	 * The values assigned to the priority attribute need not to be consecutive(can be random numbers).
	 */

	@Test(priority = 3)
	public void logout() {
		System.out.println("Logout from Application........");
	}
	
	@Test(priority = 1)
	public void openApp() {
		System.out.println("Opening Application........");
	}
	@Test(priority = 2)
	public void login() {
		System.out.println("Login to Application........");
	}

	

}
