package videos43.subpack;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class1 {
	@BeforeTest
	public void bt() {
		System.out.println("BeforeTest from Class1");
	}
	@BeforeClass
	public void testLogin() {
		System.out.println("This is Login from class1");
	}
	@Test
	public void testSearch() {
		System.out.println("This is search from class1");
	}
	@AfterClass
	public void testLogout() {
		System.out.println("This is Logout from class1");
	}
	@AfterTest
	public void at() {
		System.out.println("AfterTest from Class1");
	}
}
