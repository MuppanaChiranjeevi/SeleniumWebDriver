package videos44;

import org.testng.annotations.Test;

public class Program115 {
	/*
	 * testCase3() will only run if all of the following pass:
		The method named method1
		All test methods in group "group1"
	 */
	@Test
	public void method1() {
	    System.out.println("Method 1 executed");
	}

	@Test(groups = "group1")
	public void groupMethod1() {
	    System.out.println("Group method 1 executed");
	}

	@Test(groups = "group1")
	public void groupMethod2() {
	    System.out.println("Group method 2 executed");
	}

	@Test(dependsOnMethods = {"method1"}, dependsOnGroups = {"group1"})
	public void testCase3() {
	    System.out.println("testCase3 runs only if method1 and all methods in group1 pass.");
	}

}

