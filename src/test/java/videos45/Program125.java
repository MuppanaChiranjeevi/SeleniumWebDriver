package videos45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Program125 {
	WebDriver driver;
	@BeforeTest
	public void setup() throws InterruptedException {
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://awesomeqa.com/ui/");
		Thread.sleep(5000);
	}
	
	@Test
	public void testLogo() {
	 Assert.assertTrue(driver.findElement(By.xpath("//*[@title=\"TheTestingAcademy eCommerce\"]")).isDisplayed());
	}
	@Test
	public void testTitle() {
	 Assert.assertEquals(driver.getTitle(),"Your Store");
	}
	@Test
	public void testURL() {
	 Assert.assertEquals(driver.getCurrentUrl(),"https://awesomeqa.com/ui/");
	 
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	
}
