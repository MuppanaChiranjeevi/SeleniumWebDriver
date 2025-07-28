package videos33and34;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;


public class Program51 {

	@Test
	public void test_DatePicker() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("txtDate")).click();
		
		WebElement year = driver.findElement(By.className("ui-datepicker-year"));
		Select yearDD = new Select(year);
		yearDD.selectByVisibleText("2029");
		
		WebElement month = driver.findElement(By.className("ui-datepicker-month"));
		Select monthDD = new Select(month);
		monthDD.selectByVisibleText("Sep");
		
		driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a[text()='30']")).click();
	}
}
