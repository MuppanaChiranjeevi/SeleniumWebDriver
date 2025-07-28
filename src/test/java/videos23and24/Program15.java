package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program15 {
	/*
	 * Syntax:-    //*[contains(@attribute, 'value')]
	 * 			   //*[contains(text(), 'partial text')]
	 */
	@Test
	public void test_textMethod() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.findElement(By.xpath("//*[contains(@placeholder,'mai')]")).sendKeys("abc@xyz.com");
		driver.findElement(By.xpath("//*[contains(@placeholder,'assw')]")).sendKeys("Abc1234");
		driver.findElement(By.xpath("//*[contains(@value,'Sub')]")).click();
		
		
	}

}
