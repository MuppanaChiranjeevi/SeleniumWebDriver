package videos35and36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program57 {
	@Test
	public void test_DragandDrop() throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demo.automationtesting.in/Static.html");
		
		WebElement Source1 = driver.findElement(By.xpath("//img[@id=\"angular\"]"));
		WebElement Source2 = driver.findElement(By.xpath("//img[@id='mongo']"));
		WebElement Source3 = driver.findElement(By.xpath("//img[@id='node']"));

		WebElement Target = driver.findElement(By.xpath("//div[@id=\"droparea\"]"));
		Actions actions = new Actions(driver);
		// building/generating an action and storing in action variable
		Action action1 = actions.dragAndDrop(Source1, Target).build();
		Thread.sleep(2000);
		Action action2 = actions.dragAndDrop(Source2, Target).build();
		Thread.sleep(2000);
		Action action3 = actions.dragAndDrop(Source3, Target).build();
		
		//performing action 
		action2.perform();
		action3.perform();
		action1.perform();
		
		
		//Actions --> a class used to perform mouse actions
		// Action --> an interface used to store generated or built actions

	}
}
