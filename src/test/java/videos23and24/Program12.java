package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program12 {
	
	@Test
	public void test() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		// all attributes should be correct/true
		driver.findElement(By.xpath("//input[@id='user-name'][@placeholder='Username']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@name='password'][@data-test='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@type='submit'][@value='Login'][@name='login-button']")).click();
		
		Assert.assertTrue(driver.findElement(By.cssSelector(".app_logo")).isDisplayed());
		
		
	}

}
