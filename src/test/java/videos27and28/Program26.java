package videos27and28;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Test;

import com.google.common.base.Function;

public class Program26 {
	@Test
	public void test_fluentWait() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		
		// Fluent Wait --> A more flexible version of explicit wait with polling frequency and exception handling.
		Wait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class)
				.ignoring(StaleElementReferenceException.class);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//syntax given in selenium official doc
		WebElement username = fluentWait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
				return driver.findElement(By.xpath("//input[@placeholder='Username']"));
			}
		});
		username.sendKeys("Admin");
		
		//using lambda expression
		WebElement password = fluentWait.until(a -> a.findElement(By.name("password"))); 
		//a is the WebDriver instance passed by the FluentWait.
		password.sendKeys("admin123");
		
		
		WebElement Login = fluentWait.until(b -> b.findElement(By.xpath("//button[normalize-space()='Login']")));
		Login.click();
		
		boolean status = fluentWait.until(c -> c.getCurrentUrl().contains("dashboard"));
		System.out.println(status);
		if(status) {
			driver.quit();
		}
			

		
	}
}
