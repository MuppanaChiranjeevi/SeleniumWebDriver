package videos29and30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program38 {
	/*
	 * An iframe (short for inline frame) is an HTML element that embeds another webpage (a separate HTML document) inside the current page. 
	 * In Selenium, it’s important because you cannot directly access elements inside an iframe without switching to it first.
	 * Since each iframe has its own DOM, Selenium needs to switch its context before interacting with any elements inside it.
	 * NoSuchElementException: If you try to locate an element inside an iframe without switching, Selenium can’t find it.
	 * How to Switch to a Frame/Iframe in Selenium (Java):
	 *  // Switch by index
		driver.switchTo().frame(0);
		
		// Switch by name or ID
		driver.switchTo().frame("frameName");
		
		// Switch by WebElement
		WebElement frameElement = driver.findElement(By.tagName("iframe"));
		driver.switchTo().frame(frameElement);
		
		// Switch Back to Default Content
		After working inside a frame or iframe, return to the main page:
		driver.switchTo().defaultContent();
		
		Or switch to the parent frame if nested:
		driver.switchTo().parentFrame();
	 *  
	 */
	@Test
	public void test_iframe() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		// Switch by index
		driver.switchTo().frame(0);
		driver.findElement(By.name("mytext1")).sendKeys("Chiranjeevi");
		
		// Switch Back to Default Content
		driver.switchTo().defaultContent(); //go back to page
		
		// Switch by WebElement
		WebElement iframe2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(iframe2);
		driver.findElement(By.name("mytext2")).sendKeys("Muppana");
		
		//switch to the parent frame
		driver.switchTo().parentFrame();
		
		// Switch by index
		driver.switchTo().frame(2);
		driver.findElement(By.name("mytext3")).sendKeys("Manasa");
		
		// Switch by WebElement --> iframe inside iframe
		WebElement iframe3 = driver.findElement(By.xpath("//iframe[contains(@src,'google')]"));
		driver.switchTo().frame(iframe3);
		driver.findElement(By.cssSelector("div[id='i6'] div[class='AB7Lab Id5V1']")).click();
		
		WebElement checkbox = driver.findElement(By.cssSelector("div[id='i24'] div[class='uHMk6b fsHoPb']"));
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].scrollIntoView(true);", checkbox);
        js.executeScript("arguments[0].click();", checkbox);

		// Switch Back to Default Content
		driver.switchTo().defaultContent(); //go back to page
		
		driver.switchTo().frame(3);
		driver.findElement(By.name("mytext4")).sendKeys("Utala");
		
				
	}

}
