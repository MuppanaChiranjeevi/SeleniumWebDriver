package videos43.subpack;

import org.testng.annotations.*;

public class Class3 {

	@BeforeSuite
	public void bs() {
		System.out.println("Before Suite");
	}
	@AfterSuite
	public void as() {
		System.out.println("After Suite");
		
	}
}
