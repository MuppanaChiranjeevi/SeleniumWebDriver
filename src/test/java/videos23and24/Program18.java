package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program18 {
	@Test
	public void test_textMethod() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/");
		//chained xpath
		boolean status = driver.findElement(By.xpath("//*[@class='header-logo']/a/img")).isDisplayed();
		System.out.println(status);
		driver.findElement(By.xpath("//div[contains(@class,'search')]/form/input")).sendKeys("Lenovo");
		driver.findElement(By.xpath("//div[contains(@class,'search')]/form/button")).click();
		
	}

}
