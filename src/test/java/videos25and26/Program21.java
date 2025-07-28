package videos25and26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program21 {
	/*
	    1) get methods
		2) conditional methods
		3) browser methods
		4) navigational methods
		5) wait methods
		
		get methods --> we can access these methods through webdriver instance
		get(url): Opens the given URL in the browser.
		getTitle(): Returns the title of the current page.	
		getCurrentUrl(): Returns the URL of the current page.
		getPageSource(): Returns the source code (HTML) of the current page.
		getWindowHandle(): Returns the window handle (ID) of the current browser window.
		getWindowHandles(): Returns the window handles (IDs) of all open browser windows.
	 */
	@Test
	public void test_getMethods() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
		// Print the page title, current URL, and source code
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Source: " + driver.getPageSource());
		String windowId=driver.getWindowHandle();
		System.out.println("Window Id: "+windowId);
		
		driver.findElement(By.partialLinkText("OrangeHRM")).click();
		
		Set<String> windowIds =driver.getWindowHandles();
		
		System.out.println("All Window IDs: " + windowIds);
		
		for(String wid:windowIds) {
			driver.switchTo().window(wid);
			driver.close();
		}
		
	}

}
