package videos39and40;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program82 {
	@Test
	 public void test_shadowDom() throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.get("https://books-pwakit.appspot.com/");
	        driver.manage().window().maximize();
	        Thread.sleep(1000);
	        SearchContext shadow = driver.findElement(By.cssSelector("book-app[apptitle='BOOKS']")).getShadowRoot();
	        Thread.sleep(1000);
	        shadow.findElement(By.cssSelector("#input")).sendKeys("Chiranjeevi");
	        
	        Thread.sleep(2000);
	        // Close the driver
	        driver.quit();
	    }
}
