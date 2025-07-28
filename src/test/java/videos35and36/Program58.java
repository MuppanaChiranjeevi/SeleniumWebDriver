package videos35and36;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program58 {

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
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		int sliderWidth = driver.findElement(By.xpath("//div[@id=\"slider-range\"]")).getSize().width;
		System.out.println("Slider width: " + sliderWidth);
		WebElement min_slider = driver.findElement(By.xpath("//div[@id=\"slider-range\"]//span[1]"));
		System.out.println("Loaction of Min Slider Before Moving: "+min_slider.getLocation());
		System.out.println("X-axis: "+min_slider.getLocation().getX());
		System.out.println("Y-axis: "+min_slider.getLocation().getY());
		
		Actions actions =new Actions(driver);
		actions.dragAndDropBy(min_slider, 100, 251).perform();
		System.out.println("Loaction of Min Slider After Moving: "+min_slider.getLocation());
		
	    WebElement max_slider = driver.findElement(By.xpath("//div[@id=\"slider-range\"]//span[2]"));
		
		System.out.println("Loaction of Max Slider Before Moving: "+max_slider.getLocation());
		actions.dragAndDropBy(max_slider, -200, 251).build().perform();
		System.out.println("Loaction of Max Slider After Moving: "+max_slider.getLocation());
	}
}
