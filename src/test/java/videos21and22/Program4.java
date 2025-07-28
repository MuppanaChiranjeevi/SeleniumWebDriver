package videos21and22;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program4 {

	@Test
	public  void testcase1()  {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com.gr/");
		driver.manage().window().maximize();
		
	    driver.findElement(By.partialLinkText("tware")).click();
	    
	    List<WebElement> elements = driver.findElements(By.className("list-group-item")); // there may be a chance of having duplicate web elements
		
		System.out.println("Total number of elements: "+elements.size());
		driver.findElement(By.xpath("//ul[@class='breadcrumb']/li[1]/a[1]")).click(); 
		List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println("Total number of images in Home Page: "+images.size());
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links in Home Page: "+links.size());
		
	}

}
