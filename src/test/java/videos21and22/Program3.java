package videos21and22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program3 {

	@Test
	public  void testcase1() {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com.gr/");
		driver.manage().window().maximize();
		
		WebElement element1 = driver.findElement(By.id("logo"));
		boolean displayStatus = element1.isDisplayed();
		System.out.println(displayStatus);
		Assert.assertTrue(displayStatus);
		
		WebElement element2 = driver.findElement(By.name("search"));
		element2.sendKeys("Mac");
		
		WebElement element3 = driver.findElement(By.className("input-group-btn"));
		element3.click();
		
        // LinkText, PartialLink -> only works with <a></a> -> anchor Tag
		WebElement element4 = driver.findElement(By.linkText("Tablets")); //full text should be given for linkText
		element4.click();
		
		WebElement element5 = driver.findElement(By.partialLinkText("oftw")); //not required full text
		element5.click();
		
	
		driver.findElement(By.tagName("img")).click(); 
		
		driver.findElement(By.xpath("//ul[@class='breadcrumb']/li[1]/a[1]")).click(); 
		
		
		/*
		 * Mostly,
		 * tagName and className are used to locate group or multiple web elements
		 * id, name, linkText, partialLinkText are used to locate specific web element
		 */
		
        
	}

}
