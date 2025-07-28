package videos25and26;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program20 {
	/*
	 * XPath axes help you navigate the DOM (HTML structure) relative to a certain element. 
	 * Think of it as directions to move from one element to others.
	 * syntax:-  //<knownXpath>/axis::tagname
	 * if we don't have attributes for an element, you can still locate that element by using any of the neighboring elements.
	 * 
	 *   Axis    			Description
	 *  child::	 Selects all children of the current node (default axis, often omitted).
		parent::	 Selects the parent of the current node.
		descendant::	 Selects all descendants (children, grand children, etc.).
		ancestor::	 Selects all ancestors (parent, grandparent, etc.).
		following-sibling::	Selects all siblings after the current node.
		preceding-sibling::	Selects all siblings before the current node.
		self::	Refers to the current node.
		following::	Selects everything after the current node in the document.
		preceding::	Selects everything before the current node in the document.
	 */
	@Test
	public void test_xpath_axes() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
		
		System.out.println(driver.findElement(By.xpath("//*[@name='password']/ancestor::form")).isDisplayed());
		System.out.println("-----------------------------------");
		
		String txt = driver.findElement(By.xpath("//*[@placeholder='Username']/preceding::div[2]")).getText();
		System.out.println(txt);
		System.out.println("-----------------------------------");
		
		List<WebElement> texts = driver.findElements(By.xpath("//*[@placeholder='Username']/following::p"));
		for(WebElement wb:texts) {
		System.out.println(wb.getText());
		}
		System.out.println("-----------------------------------");
		
		List<WebElement> labels = driver.findElements(By.xpath("//*[@class='oxd-form']/descendant::label"));
		for(WebElement wb:labels) {
		System.out.println(wb.getText());
		}
		System.out.println("-----------------------------------");

		driver.quit();
	}

}
