package videos23and24;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program9 {
	/*
	 * CSS Selectors
	tag id                tag#id  
	tag class             tag.classname  
	tag attribute         tag[attribute="value"]  
	tag class attribute   tag.classname[attribute="value"]
	
	tag is optional
	#id
	.classname
	[attribute="value"]
	.classname[attribute="value"]
	
	*/

	@Test
	public  void testcase1() throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize(); // Maximize the browser window
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    
	    driver.findElement(By.cssSelector("input.oxd-input[placeholder='Username']")).sendKeys("Admin");
	    driver.findElement(By.cssSelector("input.oxd-input[placeholder='Password']")).sendKeys("admin123");
	    driver.findElement(By.cssSelector(".oxd-button[type='submit']")).click();
	    
	    
	    
	}

}
