package videos43;

import org.testng.annotations.AfterGroups;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

public class Program102 {
	@BeforeGroups("regression")
	public void beforeGroup() {
	    System.out.println("Before Regression Group");
	}

	@AfterGroups("regression")
	public void afterGroup() {
	    System.out.println("After Regression Group");
	}

	@Test(groups = "regression")
	public void regressionTest1() {
	    System.out.println("Regression Test 1");
	}
	@Test(groups = "regression")
	public void regressionTest2() {
	    System.out.println("Regression Test 2");
	}

}
