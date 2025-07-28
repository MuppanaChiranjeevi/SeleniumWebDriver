package videos21and22;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program2 {

	@Test
	public  void testcase1() {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.nopcommerce.com/");
		String title = driver.getTitle();
		System.out.println(title);
		
		Assert.assertEquals(driver.getTitle(), "nopCommerce demo store. Home page title");
		
		driver.quit();
	}

}
