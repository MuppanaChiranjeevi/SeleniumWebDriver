package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program17 {
	@Test
	public void test_textMethod() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.findElement(By.xpath("//*[contains(@id,'rstNa')]")).sendKeys("Manasa");
		driver.findElement(By.xpath("//*[starts-with(@placeholder,'Last')]")).sendKeys("Utla");
		
	}

}
