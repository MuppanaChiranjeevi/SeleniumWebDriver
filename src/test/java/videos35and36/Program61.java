package videos35and36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program61 {

	// Slider is an web element which we can handle only through mouse actions
	
	// https://www.tutorialspoint.com/selenium/practice/slider.php
	// https://testautomationcentral.com/demo/slider_controls.html
	// https://demo.automationtesting.in/Slider.html
	// https://letcode.in/slider
	// https://practice.expandtesting.com/horizontal-slider
	// https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/
	@Test
	public void test_slider() throws InterruptedException {
		
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://letcode.in/slider");
		WebElement slider = driver.findElement(By.name("generate"));
		int sliderWidth = slider.getSize().width;
		System.out.println("Slider width: " + sliderWidth);
		WebElement button = driver.findElement(By.xpath("//button[normalize-space()='Get Countries']"));
		Actions actions = new Actions(driver);
		actions.clickAndHold(slider).moveByOffset(sliderWidth - 10, 0).release().perform();
		button.click();
		Thread.sleep(2000);
		actions.dragAndDropBy(slider, -100, 0).perform();
		button.click();
		


	}
}
