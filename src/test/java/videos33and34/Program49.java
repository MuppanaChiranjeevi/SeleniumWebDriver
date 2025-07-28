package videos33and34;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program49 {
	@Test
	public void test_datePicker() throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://jqueryui.com/datepicker/");
		driver.switchTo().frame(0);
		
		//using send keys
//		driver.findElement(By.cssSelector("#datepicker")).sendKeys("04/07/2025"); // mm/dd/yyyy
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("#datepicker")).clear();
		
		//using date picker

		selectFutureDate("July", "4", "2026", driver);
		selectPastDate("July", "4", "2024", driver);
	}
	
	public static void selectFutureDate( String mon, String date, String year,WebDriver driver) 
	{
		driver.findElement(By.cssSelector("#datepicker")).click();
		
		while(true) {
			String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if (currentMonth.equalsIgnoreCase(mon)&&currentYear.equals(year)) {
				break;
			}
			else {
				driver.findElement(By.xpath("//a[@title='Next']")).click(); // future date
			}
		}
		
		List<WebElement> dates = driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]/tbody/tr/td/a"));
		
		for(WebElement dt: dates) 
		{
			if(dt.getText().equals(date)) 
			{
				dt.click();
				break;
			}
		}
	}
	public static void selectPastDate( String mon, String date, String year,WebDriver driver) 
	{
		driver.findElement(By.cssSelector("#datepicker")).click();
		
		while(true) {
			String currentMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			
			if (currentMonth.equalsIgnoreCase(mon)&&currentYear.equals(year)) {
				break;
			}
			else {
				
				driver.findElement(By.xpath("//a[@title='Prev']")).click(); // past date
			}
		}
		
		List<WebElement> dates = driver.findElements(By.xpath("//table[@class=\"ui-datepicker-calendar\"]/tbody/tr/td/a"));
		
		for(WebElement dt: dates) 
		{
			if(dt.getText().equals(date)) 
			{
				dt.click();
				break;
			}
		}
	}
}
