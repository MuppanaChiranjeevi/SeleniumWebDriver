package videos29and30;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Program37 {
	
	@Test
	public void test_prompts_practice() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("alertBtn"))).click();
		Thread.sleep(3000);
	    wait.until(ExpectedConditions.alertIsPresent()).accept();
	    
	    driver.findElement(By.cssSelector("#confirmBtn")).click();
	    Thread.sleep(3000);
	    driver.switchTo().alert().accept();
		
	    driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
	    Thread.sleep(3000);
	    Alert prompt = driver.switchTo().alert();
	    prompt.sendKeys("Chiranjeevi");
	    prompt.accept();
	    }

}
