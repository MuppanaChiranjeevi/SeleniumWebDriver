package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program16 {
	/*
	 * Syntax:-    //*[starts-with(@attribute, 'value')]
	 * 			   //*[starts-with(text(), 'Start of text')]
	 */
	@Test
	public void test_textMethod() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://awesomeqa.com/practice.html");
		driver.findElement(By.xpath("//*[starts-with(@name,'first')]")).sendKeys("Infosys");
		driver.findElement(By.xpath("//*[starts-with(@name,'last')]")).sendKeys("Limited");
		driver.findElement(By.xpath("//input[starts-with(@value,'Auto')]")).click();
		
		driver.findElement(By.xpath("//*[starts-with(text(),'But')]")).click();
		driver.findElement(By.xpath("//*[contains(text(),'to Down')]")).click();
		
		
	}

}
