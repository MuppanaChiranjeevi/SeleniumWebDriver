package videos37and38;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program66 {
	/*
	 * window.scrollBy(x, y):
		Scrolls the window by a specific number of pixels.
		x → horizontal scroll (left/right)
		y → vertical scroll (up/down)
	 */
	@Test
	public void test_JsExecutor() throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		
		JavascriptExecutor js = driver;         // directly storing child object into parent variable
		

		// Scroll down by pixel number
		// JavaScript command scrolls the web page vertically downward by 3000 pixels.
		js.executeScript("window.scrollBy(0, 3000);");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		Thread.sleep(2000);
		
		// Scroll up by pixel number
		js.executeScript("window.scrollBy(0, -2000);");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		Thread.sleep(2000);
		
		// scrollIntoView
		WebElement India = driver.findElement(By.xpath("//tr[normalize-space()='India']"));
		js.executeScript("arguments[0].scrollIntoView();",India);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		Thread.sleep(2000);
		
		//scroll to end
		js.executeScript("window.scrollBy(0, document.body.scrollHeight)",India);
		System.out.println(js.executeScript("return window.pageYOffset;"));
		Thread.sleep(2000);
		// scroll to initial position
		js.executeScript("window.scrollBy(0, -document.body.scrollHeight)",India);
		System.out.println(js.executeScript("return window.pageYOffset;"));
	
	}

}
