package videos44;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Program111 {
	/*
	 * In TestNG, dependency methods refer to test methods that are dependent on the success or execution of other test methods.
	 * In TestNG, dependency methods allow you to control the execution order of test methods by specifying 
	 * that one test method depends on the successful execution of other test methods.
	 * This is useful when a test case requires certain preconditions to be met, ensuring tests 
	 * run in a logical sequence or skip if dependencies fail.
	 * Note:- You can use the dependsOnMethods attribute in the @Test annotation to set dependencies.
	 * Annotations Used:
			@Test(dependsOnMethods): Specifies that a test method depends on one or more other test methods.
			@Test(dependsOnGroups): Specifies that a test method depends on one or more groups of test methods.
	 * Key Attributes:
			dependsOnMethods: Takes an array of method names (e.g., dependsOnMethods = {"method1", "method2"}).
			dependsOnGroups: Takes an array of group names (e.g., dependsOnGroups = {"group1", "group2"}).
			alwaysRun: If set to true, the test method runs even if its dependencies fail (e.g., @Test(dependsOnMethods = {"method1"}, alwaysRun = true)).
	 * What Happens on Failure?
	   If any of the methods listed in dependsOnMethods:
	   		Fails: the dependent method is skipped.
			Is Skipped: the dependent method is also skipped.			
	 * 
	 * 
	 */

	    @Test
	    public void loginTest() {
	        System.out.println("Login test");
	        // Assume login is successful
	        Assert.assertTrue(true);
	    }

	    @Test(dependsOnMethods = {"loginTest"})
	    public void dashboardTest() {
	        System.out.println("Dashboard test after login");
	    }
	}

