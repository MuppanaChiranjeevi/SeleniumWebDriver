package videos42;

import org.testng.annotations.Test;

public class Program95 {
	/*
	 * In TestNG, if you do not explicitly set the priority attribute in a @Test annotation, it is assigned a default value of 0
	 */
	@Test
	public void testA() {
	    System.out.println("Test A:priority = 0");
	}

	@Test(priority = 1)
	public void testB() {
	    System.out.println("Test B: priority = 1");
	}

	@Test(priority = -1)
	public void testC() {
	    System.out.println("Test C: priority = -1");
	}



}
