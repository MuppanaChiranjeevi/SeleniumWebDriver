package videos35and36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program56 {
	@Test
	public void test_DragandDrop() throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		
		WebElement Source1 = driver.findElement(By.xpath("//li[@id=\"credit2\"]"));
		WebElement Source2 = driver.findElement(By.xpath("//li[@id='fourth']"));
		WebElement Source3 = driver.findElement(By.xpath("//li[@id=\"credit1\"]"));
		WebElement Source4 = driver.findElement(By.xpath("//div[@id='products']//li[2]"));
		WebElement Target1 = driver.findElement(By.xpath("//ol[@id=\"bank\"]/li"));
		WebElement Target2 = driver.findElement(By.xpath("//ol[@id='amt7']/li"));
		WebElement Target3 = driver.findElement(By.xpath("//ol[@id=\"loan\"]/li"));
		WebElement Target4 = driver.findElement(By.xpath("//ol[@id='amt8']/li"));
		Actions actions = new Actions(driver);
		actions.dragAndDrop(Source1, Target1).perform();
		Thread.sleep(2000);
		actions.dragAndDrop(Source2, Target2).perform();
		Thread.sleep(2000);
		actions.dragAndDrop(Source3, Target3).perform();
		Thread.sleep(2000);
		actions.dragAndDrop(Source4, Target4).perform();
	}
}
