package videos35and36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program60 {

	// Slider is an web element which we can handle only through mouse actions
	
	// https://www.tutorialspoint.com/selenium/practice/slider.php
	// https://testautomationcentral.com/demo/slider_controls.html
	// https://demo.automationtesting.in/Slider.html
	// https://letcode.in/slider
	// https://practice.expandtesting.com/horizontal-slider
	// https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/
	@Test
	public void test_slider() {
		
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.tutorialspoint.com/selenium/practice/slider.php");
		WebElement slider = driver.findElement(By.id("ageInputId"));
		int sliderWidth = driver.findElement(By.id("ageInputId")).getSize().width;
		System.out.println("Slider width: " + sliderWidth);
		
		Actions actions = new Actions(driver);
		actions.clickAndHold(slider).moveByOffset(300, 0).release().perform();
		actions.dragAndDropBy(slider, -200, 0).perform();
		


	}
}
