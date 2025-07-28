package videos27and28;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program24 {

	/*
	 * What is Synchronization in Selenium?
		  Synchronization in Selenium refers to the coordination between the Selenium WebDriver script and the web application’s response time.
		  In web testing, web pages may take time to load elements, render animations, or fetch data dynamically. 
		  If the script tries to interact with elements before they are ready, it causes errors or test failures.
		  
		  Common Errors Due to Synchronization Issues:
			NoSuchElementException (	Element is not yet present in the DOM)
			ElementNotVisibleException (Element exists but is not visible-->(Deprecated))
			ElementClickInterceptedException (Click is blocked by another element)
			ElementNotInteractableException (Element is not in a state to interact)
			TimeoutException (Waited for a condition, but it never happened)
			
	   How to Solve Synchronization Problems in Selenium?
	   	  Selenium provides several wait mechanisms to handle synchronization:
			1. Implicit Wait(Global Timeout)
			   Waits for a defined time before throwing NoSuchElementException if element is not found.
			   Applies globally to all elements
			   Not suitable for elements with varying load times(highly dynamic)
			2. Explicit Wait
			   Waits for a specific condition to occur for a particular element before proceeding further.
			   Applied to a particular web element.
			   More flexible and reliable than implicit waits.
			   Best suited for dynamic content
			   Commonly used with WebDriverWait and ExpectedConditions in Selenium.
			3. Fluent Wait
			   Similar to Explicit Wait, but allows customization of:
			   Polling frequency
			   Exception handling
			   Ideal for highly dynamic pages
			   More control over how Selenium waits
			4. Thread.sleep() (Hard Wait)
			   Hard coded delay but easy to use
			   Forces the script to pause for a fixed time.
			   🚫 Not recommended: Inefficient and unreliable.
			   
	   Best Practices for Synchronization in Selenium
		Prefer Explicit Wait for elements that load dynamically.
		Use Fluent Wait for complex conditions and varying load times.
		Avoid Thread.sleep() unless debugging.
		Avoid mixing Implicit and Explicit Waits — it can cause unpredictable behavior.
			   
	 */
	@Test
	public void test_implicitWait() {
		
		WebDriver driver = new EdgeDriver();
		// Implicit wait: wait up to 5 seconds for elements to be found
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));   
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.tagName("button")).click();
		
		driver.quit();
	}
}
