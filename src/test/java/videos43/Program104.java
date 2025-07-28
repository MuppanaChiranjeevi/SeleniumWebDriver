package videos43;

import org.testng.annotations.*;

public class Program104 {
	@BeforeClass
	public void testLogin() {
		System.out.println("This is Login");
	}
	@AfterClass
	public void testLogout() {
		System.out.println("This is Logout");
	}
	@Test(priority = 1)
	public void testSearch() {
		System.out.println("This is search");
	}
	@Test(priority = 2)
	public void testAdvSearch() {
		System.out.println("This is Advanced search");
	}
}
