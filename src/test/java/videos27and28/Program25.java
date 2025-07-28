package videos27and28;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Program25 {
	@Test
	public void test_explicitWait() {
		WebDriver driver =new ChromeDriver();
		WebDriverWait expWait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		WebElement username = expWait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		username.sendKeys("Admin");
		/*
		 * Common Expected Conditions:
				alertIsPresent()
				elementSelectionStateToBe()
				elementToBeClickable()
				elementToBeSelected()
				frameToBeAvaliableAndSwitchToIt()
				invisibilityOfTheElementLocated()
				invisibilityOfElementWithText()
				presenceOfAllElementsLocatedBy()
				presenceOfElementLocated()
				textToBePresentInElement()
				textToBePresentInElementLocated()
				textToBePresentInElementValue()
				titleIs()
				titleContains()
				urlContains()
				visibilityOf()
				visibilityOfAllElements()
				visibilityOfAllElementsLocatedBy()
				visibilityOfElementLocated()
		 */
		WebElement password = expWait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
		password.sendKeys("admin123");
		
		WebElement Login = expWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login'] ")));
		Login.click();
		
		Boolean status = expWait.until(ExpectedConditions.urlContains("dashboard"));
        System.out.println(status);
        
		if(status) {
		driver.quit();
		}
		
	}

}
