package videos37and38;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program65 {
	/*
	✅ What is JavascriptExecutor?
		JavascriptExecutor is an interface in Selenium that allows you to execute JavaScript code 
		directly within the browser from your Java test scripts.
		It is implemented by the RemoteWebDriver class, which means all browser-specific driver classes 
		like ChromeDriver, FirefoxDriver, etc., also support it.
	    The executeScript() method of the JavascriptExecutor interface is used to run JavaScript code within 
	    the context of the currently loaded page in the WebDriver.
	✅ Why use JavascriptExecutor?
		Sometimes, certain actions cannot be performed easily using standard WebDriver methods. For example:
		Clicking hidden elements
		Scrolling to an element
		Set value in a disabled input field
		Getting values from elements not accessible via regular locators
		Executing custom JavaScript functions on a page
	✅ Syntax:
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("JavaScript code here");
	✅ Key Points:
		executeScript() is used for synchronous JavaScript execution.
		You can pass arguments to the script using arguments[index].
		It returns an Object which you can cast to appropriate type if needed.
	Explanation:
		driver is usually declared as type WebDriver, which is a superinterface of JavascriptExecutor.
		But to access JavaScript execution methods like executeScript(), you need to cast driver to JavascriptExecutor.
	*/ 
	@Test
	public void test_ScrollPage() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		//ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;  //upcasting due to driver variable type
		//JavascriptExecutor js = driver;                   // directly storing child object into parent variable
		
		// scroll bar is not a web element
		// scroll bar belongs to browser not to the application
		// Scroll down the page:
		// JavaScript command scrolls the web page vertically downward by 1000 pixels.
		js.executeScript("window.scrollBy(0, 1000);");
		Thread.sleep(2000);
		
		// Scroll up the page:
		js.executeScript("window.scrollBy(0, -600);");
		
		//Return page title:
		String title = (String) js.executeScript("return document.title;");
		System.out.println(title);
		
		// passing text to input box --> alternate to send keys
		WebElement Name = driver.findElement(By.id("name"));
		js.executeScript("arguments[0].setAttribute('value','Chiranjeevi');", Name);
		// arguments[0] represents the element we are passing here(Name).
		// Element we passed gets stored in arguments[0]	
		WebElement email = driver.findElement(By.id("email"));
		js.executeScript("arguments[0].setAttribute('value','chiru.m@gmail.com')", email);
		
		// Click an element (even if not interactable through WebDriver)
		WebElement male = driver.findElement(By.id("male"));
		js.executeScript("arguments[0].click()", male);
	}

}
