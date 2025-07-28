package videos44;

import org.testng.annotations.Test;

public class Program113 {
	@Test(groups = "inital")
	public void setup() {
	    System.out.println("Setup done");
	}

	@Test(dependsOnGroups = {"initial"})
	public void runTest() {
	    System.out.println("Running test after setup");
	}

}
