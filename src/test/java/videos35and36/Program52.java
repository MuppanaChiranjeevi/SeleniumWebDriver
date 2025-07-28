package videos35and36;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program52 {

	@Test
	public void test_mouseHoverActions(){
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://awesomeqa.com/ui/");
		WebElement Desktops = driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		WebElement Mac = driver.findElement(By.xpath("//a[normalize-space()='Mac (1)']"));
		Actions actions = new Actions(driver);
		
		// Mouse Hover --> moveToElement(WebElement)
		
		/*build() Generates a composite action containing all actions so far, ready to be performed
		  you may want to call perform() instead to actually perform/complete the actions.*/
		
		//actions.moveToElement(Desktops).moveToElement(Mac).click().build().perform();
		

		/* perform() method itself capable of building an action and performing the action 
		   perform() method internally calls the build() method */
		
		actions.moveToElement(Desktops).moveToElement(Mac).click().perform();
		
	}
}
