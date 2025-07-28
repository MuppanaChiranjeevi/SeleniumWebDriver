package videos31and32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Program40 {
	/*
	 * In Selenium with Java, dropdowns are UI elements that allow users to select one option from a list.
	 *  1. Standard Dropdowns (HTML <select> tag)
			These dropdowns are built using the HTML <select> element. 
			Selenium provides a special class called Select (from org.openqa.selenium.support.ui.Select) to handle these.
	 *
	 *. 2. Custom (Non-Select) Dropdowns or Bootstrap dropdown
			These are not based on the <select> element. Instead, they are made with div, ul/li, span, or other HTML elements and styled with JavaScript/CSS.
			Since the Select class won't work here, You must interact with them using standard WebDriver methods (click, sendKeys, etc.).
		
		📌 Additional methods:
			getOptions() – returns all options in the dropdown.
			getFirstSelectedOption() – returns the currently selected option.
	 */
	@Test
	public void test_dropdown() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement dropdownElement   = driver.findElement(By.id("country"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", dropdownElement);
	    
		Select dropdown = new Select(dropdownElement );
		Thread.sleep(1000);
		dropdown.selectByIndex(3);
		Thread.sleep(1000);
		dropdown.selectByValue("india");
		Thread.sleep(1000);
		dropdown.selectByVisibleText("Japan");
		
		Thread.sleep(1000);
		dropdown.selectByIndex(0);
		Thread.sleep(1000);
		dropdown.selectByValue("france");
		Thread.sleep(1000);
		dropdown.selectByVisibleText("Brazil");
		
		List<WebElement> options =  dropdown.getOptions();
		System.out.println("Total number of options: "+options.size());
		System.out.println("-----------All Options----------");
		for(WebElement wb : options) {
			System.out.println(wb.getText());
			dropdown.selectByVisibleText(wb.getText());
			Thread.sleep(1000);
		}
		System.out.println("-------------------------------");
		for(int i =0; i<options.size();i++) {
			System.out.println(options.get(i).getText());
			dropdown.selectByIndex(i);
			Thread.sleep(1000);
		}
		System.out.println("-------------------------------");
		System.out.println("currently selected option: "+dropdown.getFirstSelectedOption().getText());
	}

}
