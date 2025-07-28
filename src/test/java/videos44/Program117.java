package videos44;

import org.testng.annotations.Test;

public class Program117 {

	@Test(priority = 1,groups = "sanity")
	public void testSanity1() {
		System.out.println("Sanity Test Case 1");
	}
	@Test(priority = 2,groups = "sanity")
	public void testSanity2() {
		System.out.println("Sanity Test Case 2");
	}
	@Test(priority = 3,groups = "sanity")
	public void testSanity3() {
		System.out.println("Sanity Test Case 3");
	}
	
	@Test(priority = 4,groups = "regression")
	public void testRegression1() {
		System.out.println("Regression Test Case 1");
	}
	@Test(priority = 5,groups = "regression")
	public void testRegression2() {
		System.out.println("Regression Test Case 2");
	}
	@Test(priority = 6,groups = "regression")
	public void testRegression3() {
		System.out.println("Regression Test Case 3");
	}
	@Test(priority = 7,groups = {"sanity","regression","functional"})
	public void testFunctional1() {
		System.out.println("Functional Test Case 1");
	}
	@Test(priority = 8,groups = {"sanity","regression","functional"})
	public void testFunctional2() {
		System.out.println("Functional Test Case 2");
	}
	@Test(priority = 9,groups = {"sanity","regression","functional"})
	public void testFunctional3() {
		System.out.println("Functional Test Case 3");
	}
}
