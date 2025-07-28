package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program13 {
	
	@Test
	public void test() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://app.vwo.com");
		// and --> both attributes should be true
		// or --> at least one attribute should be true
		driver.findElement(By.xpath("//input[@name='username' and @id='login-username']")).sendKeys("atb11x@vw0.com");
		driver.findElement(By.xpath("//input[@name='password' or @id='wrongId']")).sendKeys("Wingify@4321");
		driver.findElement(By.xpath("//*[@class='checkbox-radio-icon' or @id='notvalid']")).click();
		driver.findElement(By.xpath("//button[@id='js-login-btn' and @data-qa='sibequkica']")).click();
		Thread.sleep(3000);
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		
		
		
	}

}
