package videos25and26;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program19 {
	/*
	 * XPath axes help you navigate the DOM (HTML structure) relative to a certain element. 
	 * Think of it as directions to move from one element to others.
	 * syntax:-  //<knownXpath>/axis::tagname
	 * if we don't have attributes for an element, you can still locate that element by using any of the neighboring elements.
	 * 
	 *   Axis    			Description
	 *  child::	 Selects all children of the current node (default axis, often omitted).
		parent::	 Selects the parent of the current node.
		descendant::	 Selects all descendants (children, grandchildren, etc.).
		ancestor::	 Selects all ancestors (parent, grandparent, etc.).
		following-sibling::	Selects all siblings after the current node.
		preceding-sibling::	Selects all siblings before the current node.
		self::	Refers to the current node.
		following::	Selects everything after the current node in the document.
		preceding::	Selects everything before the current node in the document.
	 */
	@Test
	public void test_xpath_axes() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://awesomeqa.com/practice.html");
		
		System.out.println(driver.findElement(By.xpath("//span[text()='First name:']/self::span")).getText());
		
		driver.findElement(By.xpath("//span[text()='First name:']/following-sibling::input")).sendKeys("Muppana");
		
		String txt = driver.findElement(By.xpath("//input[@name='lastname']/preceding-sibling::span")).getText();
		System.out.println(txt);
	
		
		List<WebElement> gender = driver.findElements(By.xpath("//div[@class='control-group'][4]/child::input"));
		
		gender.get(0).click();
		Thread.sleep(2000);
		gender.get(1).click();

		System.out.println(driver.findElement(By.xpath("//div[@class='control-group'][5]/parent::div")).isDisplayed());
		
		
	}

}
