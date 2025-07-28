package videos35and36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program53 {
	@Test
	public void test_RightAndDoubleClick() throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		// RightClick --> context click and menu appeared is context menu
		WebElement element = driver.findElement(By.xpath("//span[text()='right click me']"));
		Actions actions = new Actions(driver);
		
		// RightClick --> contextClick(element)
		actions.contextClick(element).perform();
		
		driver.findElement(By.xpath("//span[normalize-space()='Copy']")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		WebElement ele = driver.findElement(By.xpath("//button[normalize-space()='Double-Click Me To See Alert']"));
		
		actions.doubleClick(ele).perform();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		
	}
}
