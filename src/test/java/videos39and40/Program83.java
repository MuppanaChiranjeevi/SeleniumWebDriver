package videos39and40;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Program83 {
    @Test
    public void test_closedshadowDom() throws InterruptedException {

        // Setup WebDriver (Chrome in this case)
        WebDriver driver = new ChromeDriver();
        driver.get("https://letcode.in/shadow");
        driver.manage().window().maximize();
        Thread.sleep(1000);

        // Access the first shadow DOM
        WebElement shadowHost1 = driver.findElement(By.cssSelector("#open-shadow"));
        SearchContext shadowRoot1 = shadowHost1.getShadowRoot();
        Thread.sleep(1000);

        // Interact with elements inside the first shadow DOM
        WebElement fnameInput = shadowRoot1.findElement(By.cssSelector("#fname"));
        fnameInput.sendKeys("Chiranjeevi");

        Thread.sleep(2000);

        //closed shadow DOM
        driver.findElement(By.xpath("(//div[@class='field'])[1]")).click();  // click near by element
        Actions act = new Actions(driver);
        act.sendKeys(Keys.TAB).perform();
        act.sendKeys("Muppana").perform();
        act.sendKeys(Keys.TAB).perform();
        act.sendKeys("xyz@gmail.com").perform();
    }
}
