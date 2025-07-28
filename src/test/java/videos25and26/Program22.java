package videos25and26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program22 {
	/*
	 * In Selenium, the WebElement interface provides several conditional methods that can be used to evaluate the state of a web element. 
	 * These methods return a boolean value (true or false) based on the condition of the element.
	 * 1. isDisplayed() : This method checks whether a web element is visible on the page or not.
	 * 2. isEnabled(): This method checks whether the element is enabled.
	 * 				   This typically means checking whether a button, input field, or any other UI element can be interacted with by the user. 
	 * 3. isSelected(): This method checks whether the element is selected. 
	 * 				    It is typically used with checkboxes, radio buttons, or options in a drop-down list.
	 */
	@Test
	public void test_conditional_methods() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.nopcommerce.com/register");
		
		WebElement logo= driver.findElement(By.xpath("//img[@alt=\"nopCommerce demo store\"]"));
		boolean status = logo.isDisplayed();
		System.out.println("Display Status of Logo: "+status);
		System.out.println("Display Status of Search Bar: "+driver.findElement(By.cssSelector("[aria-label=\"Search store\"]")).isDisplayed());
		System.out.println("------------------------------------------");
		System.out.println("is Firstname Enabled:"+driver.findElement(By.id("FirstName")).isEnabled());
		//chained xpath used here
		System.out.println("is Search Button Enabled:"+driver.findElement(By.xpath("//*[@id=\"small-search-box-form\"]/button")).isEnabled());  
		System.out.println("is checkbox Enabled:"+driver.findElement(By.id("Newsletter")).isEnabled());  
		System.out.println("------------------------------------------");
		WebElement male = driver.findElement(By.xpath("//input[@id='gender-male']"));
		WebElement female = driver.findElement(By.xpath("//input[@id='gender-female']"));
		System.out.println("Before Selection............");
		System.out.println("Select status of male: "+male.isSelected());
		System.out.println("Select status of female: "+female.isSelected());
		
		male.click();
		System.out.println("After selecting Male............");
		System.out.println("Select status of male: "+male.isSelected());
		System.out.println("Select status of female: "+female.isSelected());
		
		female.click();
		System.out.println("After selecting Female............");
		System.out.println("Select status of male: "+male.isSelected());
		System.out.println("Select status of female: "+female.isSelected());
		System.out.println("------------------------------------------");
		WebElement checkbox = driver.findElement(By.id("Newsletter"));
		System.out.println("Before............");
		System.out.println("Select status: "+checkbox.isSelected());
		checkbox.click();
		System.out.println("After............");
		System.out.println("Select status: "+checkbox.isSelected());
		
	}
	

}
