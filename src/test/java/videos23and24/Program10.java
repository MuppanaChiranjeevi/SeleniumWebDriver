package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program10 {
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
		
		WebDriver driver = new EdgeDriver();
	    driver.manage().window().maximize(); // Maximize the browser window
	    driver.get("https://demo.nopcommerce.com/");
	    
	    driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Apple");
	    Thread.sleep(1000);
	    driver.findElement(By.cssSelector("input#small-searchterms")).clear();
	    
	    driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("HTC");
	    Thread.sleep(1000);
	    driver.findElement(By.cssSelector("#small-searchterms")).clear();
	    
	    driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Adidas");
	    Thread.sleep(1000);
	    driver.findElement(By.cssSelector("input.search-box-text")).clear();
	    
	    driver.findElement(By.cssSelector(".search-box-text")).sendKeys("Mac");
	    Thread.sleep(1000);
	    driver.findElement(By.cssSelector(".search-box-text")).clear();
	    
	    driver.findElement(By.cssSelector("input[name='q']")).sendKeys("Samsung");
	    Thread.sleep(1000);
	    driver.findElement(By.cssSelector("input[name='q']")).clear();
	    
	    driver.findElement(By.cssSelector("[name='q']")).sendKeys("Pride and Prejudice");
	    Thread.sleep(1000);
	    driver.findElement(By.cssSelector("[name='q']")).clear();
	    
	    driver.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']")).sendKeys("Physical Gift Card");
	    Thread.sleep(1000);
	    driver.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']")).clear();
	    
	    driver.findElement(By.cssSelector(".search-box-text[placeholder='Search store']")).sendKeys("HP Spectre");
	    
	    
	    
	    
	    
	}

}
