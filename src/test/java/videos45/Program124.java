package videos45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Program124 {
	WebDriver driver;
	@BeforeTest
	public void setup() throws InterruptedException {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		Thread.sleep(5000);
	}
	
	@Test
	public void testLogo() {
	 Assert.assertTrue(driver.findElement(By.xpath("//h1")).isDisplayed());
	}
	@Test
	public void testTitle() {
	 Assert.assertEquals(driver.getTitle(),"CURA Healthcare Service");
	}
	@Test
	public void testURL() {
	 Assert.assertEquals(driver.getCurrentUrl(),"https://katalon-demo-cura.herokuapp.com/");
	 
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
	
}
