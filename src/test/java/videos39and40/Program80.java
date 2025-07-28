package videos39and40;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program80 {
	/*
	 * DOM stands for Document Object Model. It is a programming interface for web documents—essentially, 
	 * it's how your web browser represents and interacts with HTML or XML documents.
	 * What is the DOM?
		The DOM represents the structure of an HTML or XML document as a tree of objects (called nodes).
		Every HTML element (like <div>, <p>, <img>, etc.) becomes a node in this tree.
		The DOM allows JavaScript (and other languages) to access and 
		manipulate these elements: change content, styles, attributes, add or remove elements, etc.
		
	   When is the DOM created?
		The DOM is created when the browser parses the HTML document. Here's the general timeline:
		HTML document starts loading.
		The browser reads the HTML line by line.
		As it reads, it parses and builds the DOM tree from the top down.
		JavaScript can interact with the DOM once it's created or during parsing (if scripts are encountered).
	 * 
	 *  The Shadow DOM is a web standard that enables encapsulation in web development. 
	 *  Shadow DOM allows you to encapsulate a part of the DOM, so the internal structure and style of the component are isolated from the rest of the main document DOM.
	 *  Elements inside a shadow DOM are hidden from the regular DOM and styled independently.
	 *  We cannot locate elements inside shadow DOM using xpath locators because elements within the shadow DOM 
	 *  are encapsulated and not part of the global document structure.
	 *  We can locate shadow DOM elements using CSS selectors.
	 *  XPath queries are limited to the main DOM
	 *  
	 *  Note:-
	 *  A shadow host is the regular DOM element that will serve as the container for a shadow DOM.
	 *  The shadow root is the entry point for the shadow DOM attached to a shadow host.
	 *  
	 *  There are two types of Shadow DOM:
		Open Shadow DOM
			An Open Shadow DOM is a Shadow DOM that can be accessed via JavaScript from the outside
		Closed Shadow DOM
			A Closed Shadow DOM is a Shadow DOM that cannot be accessed via JavaScript from outside the shadow host element. 
			It is "closed" because the shadow root is encapsulated and hidden from external access.
	 */

	@Test
	public void test_shadowDom() throws InterruptedException {
		//This Element is inside single shadow DOM.
		WebDriver driver = new EdgeDriver();
		driver.get("https://dev.automationtesting.in/shadow-dom");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		WebElement shadowHost1 = driver.findElement(By.cssSelector("#shadow-root"));
		SearchContext shadowRoot1 = shadowHost1.getShadowRoot();
		Thread.sleep(1000);
		WebElement shadowElement = shadowRoot1.findElement(By.cssSelector("#shadow-element"));
		System.out.println(shadowElement.getText());
		
		//This Element is inside 2 nested shadow DOM.
		Thread.sleep(1000);
		WebElement shadowHost2 = shadowRoot1.findElement(By.cssSelector("#inner-shadow-dom"));
		SearchContext shadowRoot2 = shadowHost2.getShadowRoot();
		Thread.sleep(1000);
		WebElement nestedShadowElement = shadowRoot2.findElement(By.cssSelector("#nested-shadow-element"));
		System.out.println(nestedShadowElement.getText());

		//This Element is inside 3 nested shadow DOM.
		Thread.sleep(1000);
		WebElement shadowHost3 = shadowRoot2.findElement(By.cssSelector("#nested-shadow-dom"));
		SearchContext shadowRoot3 = shadowHost3.getShadowRoot();
		Thread.sleep(1000);
		WebElement multiNestedShadowElement =  shadowRoot3.findElement(By.cssSelector("#multi-nested-shadow-element"));
		System.out.println(multiNestedShadowElement.getText());
	}
}
