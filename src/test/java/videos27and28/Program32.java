package videos27and28;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program32 {
	
	@Test
	public void test_assignment() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("Selenium");
		driver.findElement(By.className("wikipedia-search-button")).click();
		
		List<WebElement> searchResults = driver.findElements(By.xpath("//*[@id='wikipedia-search-result-link']/a"));
		
		for(WebElement w : searchResults) {
			w.click();
		}
		
		Set<String> windowIds = driver.getWindowHandles();
		
		for(String wid : windowIds) {
			driver.switchTo().window(wid);
			String title = driver.getTitle();
			System.out.println(title);
			if (title.toLowerCase().contains("biology") || title.toLowerCase().contains("software")) {
			System.out.println(driver.getCurrentUrl());
			driver.close();
			}
		}
		
		
	}

}
