package videos29and30;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Program35 {

	@Test
	public void test_alertExplicitWait() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://letcode.in/alert");
		
		driver.findElement(By.id("accept")).click();
		Thread.sleep(2000);
		Alert SimpleAlert = wait.until(ExpectedConditions.alertIsPresent());
		SimpleAlert.accept();
		
		driver.findElement(By.xpath("//button[@id='confirm']")).click();
		Thread.sleep(2000);
		Alert ConfirmAlert = wait.until(ExpectedConditions.alertIsPresent());
		ConfirmAlert.accept();
		
		driver.findElement(By.cssSelector("#prompt")).click();
		Thread.sleep(2000);
		Alert PromtAlert = wait.until(ExpectedConditions.alertIsPresent());
		PromtAlert.sendKeys("Hello World!");
		PromtAlert.accept();
		
		Thread.sleep(5000);
		driver.quit();
	}
}
