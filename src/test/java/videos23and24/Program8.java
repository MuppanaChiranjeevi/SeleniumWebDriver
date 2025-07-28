package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program8 {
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
	public  void testcase1() {
		// TODO Auto-generated method stub
		
		WebDriver driver = new EdgeDriver();
	    driver.manage().window().maximize(); // Maximize the browser window
	    driver.get("https://awesomeqa.com/practice.html");
	    
	    driver.findElement(By.cssSelector("input[name='firstname']")).sendKeys("Chiranjeevi");
	    driver.findElement(By.cssSelector("[name='lastname']")).sendKeys("Muppana");
	    
	    driver.findElement(By.cssSelector(".btn[name='submit']")).click();
	    driver.findElement(By.cssSelector("button.btn[name='submit']")).click();
	
		// Dev tools may not be able to find some elements (eg; shadow-root elements or hidden elements)
		// use selector hub for locators
	}

}
