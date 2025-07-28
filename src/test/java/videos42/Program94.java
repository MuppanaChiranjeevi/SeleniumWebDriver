package videos42;

import org.testng.annotations.Test;

public class Program94 {
	@Test(priority = 10)
	public void testA() {
	    System.out.println("Test A");
	}

	@Test(priority = 30)
	public void testB() {
	    System.out.println("Test B");
	}

	@Test(priority = 20)
	public void testC() {
	    System.out.println("Test C");
	}

}
