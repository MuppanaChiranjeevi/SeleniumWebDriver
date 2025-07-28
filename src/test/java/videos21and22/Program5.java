package videos21and22;

import java.util.List;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program5 {

	@Test
	public  void testcase1() {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com.gr/");
		driver.manage().window().maximize();
		
		 List<WebElement> elements = driver.findElements(By.name("search"));
		 System.out.println(elements.size());
		 elements.get(0).sendKeys("Mac");
		 
		 /*
		  * Scenario 1: Locator is matching with single web element
			findElement(locator)   ---> single web element     WebElement  
			findElements(locator)  ---> single web element     List<WebElement> --> stores single element in list
		  */
		 
		 WebElement element = driver.findElement(By.tagName("a"));
		 element.click();
		 /*
		  * Scenario 2: Locator is matching with multiple web elements
			findElement(locator)   ---> single web element     WebElement -->returns the first element from multiple elements
			findElements(locator)  ---> Multiple web elements     List<WebElement> 
		  */
		 
		 List<WebElement> elems = driver.findElements(By.id("chinna"));
		 System.out.println(elems.size());  // returns 0
		 
		 WebElement elem = driver.findElement(By.id("chiru"));
		 /*
		  * Scenario 3: Locator is not matching with any element
			findElement(locator)   ---> NoSuchElementException
			findElements(locator)  ---> will not throw any exception --> list size will be zero means no elements in the list (empty list)
		  */
		 
		
        
	}

}
