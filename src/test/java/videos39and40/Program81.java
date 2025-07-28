package videos39and40;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program81 {
	@Test
	 public void test_shadowDom() throws InterruptedException {
	        // Setup WebDriver (Edge in this case)
	        WebDriver driver = new EdgeDriver();
	        driver.get("https://dev.automationtesting.in/shadow-dom");
	        driver.manage().window().maximize();
	        
	        // Adding a small delay to let the page load
	        Thread.sleep(1000);

	        // Use JavaScriptExecutor to interact with the shadow DOM
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        
	        // Step 1: Access the first shadow root (single shadow DOM)
	        WebElement shadowHost1 = driver.findElement(By.cssSelector("#shadow-root"));
	        SearchContext shadowRoot1 = (SearchContext) js.executeScript("return arguments[0].shadowRoot", shadowHost1);
	        
	        // Wait for the shadow root to be accessible
	        Thread.sleep(1000);

	        // Access the element inside the first shadow DOM
	        WebElement shadowElement = shadowRoot1.findElement(By.cssSelector("#shadow-element"));
	        System.out.println("Text from first shadow DOM: " + shadowElement.getText());

	        // Step 2: Access the second nested shadow root (nested shadow DOM)
	        WebElement shadowHost2 = shadowRoot1.findElement(By.cssSelector("#inner-shadow-dom"));
	        SearchContext shadowRoot2 = (SearchContext) js.executeScript("return arguments[0].shadowRoot", shadowHost2);

	        // Wait for the second shadow root to be accessible
	        Thread.sleep(1000);

	        // Access the element inside the second nested shadow DOM
	        WebElement nestedShadowElement = shadowRoot2.findElement(By.cssSelector("#nested-shadow-element"));
	        System.out.println("Text from nested shadow DOM: " + nestedShadowElement.getText());

	        // Step 3: Access the third nested shadow root (3 layers of shadow DOM)
	        WebElement shadowHost3 = shadowRoot2.findElement(By.cssSelector("#nested-shadow-dom"));
	        SearchContext shadowRoot3 = (SearchContext) js.executeScript("return arguments[0].shadowRoot", shadowHost3);

	        // Wait for the third shadow root to be accessible
	        Thread.sleep(1000);

	        // Access the element inside the third nested shadow DOM
	        WebElement multiNestedShadowElement = shadowRoot3.findElement(By.cssSelector("#multi-nested-shadow-element"));
	        System.out.println("Text from multi-nested shadow DOM: " + multiNestedShadowElement.getText());

	        // Close the driver
	        driver.quit();
	    }
}
