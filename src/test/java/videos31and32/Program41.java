package videos31and32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Program41 {

	@Test
	public void test_bootstrapDropdown() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://practice.expandtesting.com/");
		wait.until(ExpectedConditions.elementToBeClickable(By.id("examples-dropdown"))).click();
		List<WebElement> options = driver.findElements(By.className("dropdown-item"));
		
	    // Click each option and navigate back
	    for (WebElement option : options) {
  
            System.out.println(option.getText());
            wait.until(ExpectedConditions.elementToBeClickable(option)).click();
            
            wait.until(ExpectedConditions.urlContains(option.getAttribute("href")));
            Thread.sleep(2000);
            driver.navigate().back();
            wait.until(ExpectedConditions.elementToBeClickable(By.id("examples-dropdown"))).click();
	    }
		driver.findElement(By.id("examples-dropdown")).click(); //to close dropdown
		
		driver.quit();
		
	}
}
