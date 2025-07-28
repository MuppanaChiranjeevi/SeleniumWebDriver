package videos35and36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program54 {
	@Test
	public void test_RightAndDoubleClick() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		
		driver.switchTo().frame("iframeResult");
		WebElement field1 = driver.findElement(By.id("field1"));
		field1.clear();
		field1.sendKeys("MUPPANA");
		WebElement element = driver.findElement(By.cssSelector("button[ondblclick='myFunction()']"));
		
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
		
		String txt = driver.findElement(By.id("field2")).getAttribute("value");
		System.out.println(txt);
		if(txt.equals("MUPPANA")) {
			System.out.println("Test Passed");
		}
		else {
			System.out.println("Test Failed");
		}
}
}