package videos31and32;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program46 {

	@Test
	public void test_Assignment() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://blazedemo.com/");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
		WebElement departureDropdown = driver.findElement(By.name("fromPort"));
		Select departure = new Select(departureDropdown);
		departure.selectByValue("Philadelphia");
		
		WebElement destinationDropdown = driver.findElement(By.name("toPort"));
		Select destination = new Select(destinationDropdown);
		destination.selectByValue("New York");
		
		driver.findElement(By.cssSelector("[type=\"submit\"]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[class=\"table\"]")));
		
		int rowSize = driver.findElements(By.xpath("//table[@class=\"table\"]//tbody/tr")).size();
		List<Double> pricelist = new ArrayList<Double>();
		for(int i=1; i<=rowSize;i++) {
			String priceString = driver.findElement(By.xpath("//table[@class=\"table\"]//tbody/tr["+i+"]/td[6]")).getText();
			pricelist.add(Double.valueOf(priceString.replace("$", "")));
		}
		Double minPrice = Collections.min(pricelist);
		System.out.println("Least Price: "+minPrice);
		for(int i=1; i<=rowSize;i++) {
			String priceString = driver.findElement(By.xpath("//table[@class=\"table\"]//tbody/tr["+i+"]/td[6]")).getText();
			if(priceString.contains(String.valueOf(minPrice))) {
				driver.findElement(By.xpath("//table[@class=\"table\"]//tbody/tr["+i+"]/td[1]")).click();
				break;
			}
		}
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h2")));
		
		driver.findElement(By.id("inputName")).sendKeys("Chiranjeevi");
		driver.findElement(By.id("city")).sendKeys("Vizianagaram");
		driver.findElement(By.id("state")).sendKeys("Andhra Pradesh");
		driver.findElement(By.cssSelector("[name=\"zipCode\"]")).sendKeys("535217");
		
		new Select(driver.findElement(By.id("cardType"))).selectByIndex(1);
		driver.findElement(By.cssSelector("[type=\"submit\"]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
		Assert.assertEquals(driver.findElement(By.tagName("h1")).getText(), "Thank you for your purchase today!");
		
	}
}
