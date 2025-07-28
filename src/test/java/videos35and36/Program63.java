package videos35and36;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program63 {
    @Test
	public void test_OpenInNewTab() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://awesomeqa.com/ui/");
		driver.findElement(By.xpath("//ul[@class=\"list-inline\"]/li[2]")).click();
		
		WebElement register = driver.findElement(By.xpath("//ul[@class=\"list-inline\"]/li[2]/ul/li[1]"));
		
		Actions actions = new Actions(driver);
		actions.keyDown(Keys.CONTROL).click(register).keyUp(Keys.CONTROL).perform();
		
		List<String> windowHandles = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(windowHandles.get(1));
		driver.findElement(By.name("firstname")).sendKeys("Chiranjeevi");
		
		driver.switchTo().window(windowHandles.get(0));
		driver.findElement(By.name("search")).sendKeys("iPhone"+Keys.ENTER);
		
	}
}
