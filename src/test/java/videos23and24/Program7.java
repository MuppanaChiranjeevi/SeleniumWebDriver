package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program7 {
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
	
	Note:- ctrl+shift+O imports all required packages.
	*/
	@Test
	public void test_CssSelectors() {
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize(); // Maximize the browser window
	    driver.get("https://demo.applitools.com/");
	    
	    driver.findElement(By.cssSelector("input#username")).sendKeys("chiranjeevi");
	    driver.findElement(By.cssSelector("#password")).sendKeys("Mpn9396");
	    
	    driver.findElement(By.cssSelector(".form-check-input")).click();
	    driver.findElement(By.cssSelector("a.btn")).click();
	    
	    Assert.assertEquals(driver.getTitle(), "ACME demo app");
	    
		
	}

}
