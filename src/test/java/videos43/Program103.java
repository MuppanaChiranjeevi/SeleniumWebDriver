package videos43;

import org.testng.annotations.*;

public class Program103 {
	@BeforeMethod
	public void testLogin() {
		System.out.println("This is Login");
	}
	@AfterMethod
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
