package videos31and32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program44 {

	@Test
	public void test_autoSuggestDropdown() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("Selenium");
		List<WebElement> options = driver.findElements(By.xpath("//ul[@role=\"listbox\"]//li//div[@role=\"option\"]"));
		System.out.println(options.size());
		
		for(WebElement option:options) {
			System.out.println(option.getText());
			if(option.getText().contains("automation")) {
				option.click();
				break;
			}
		}
		
	}
}
