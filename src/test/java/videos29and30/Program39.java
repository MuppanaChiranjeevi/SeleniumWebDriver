package videos29and30;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program39 {

	@Test
	public void test_iframe_practice() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://the-internet.herokuapp.com/iframe");
		driver.findElement(By.cssSelector("[aria-label=\"Close\"]")).click();
		//Switch by id
		driver.switchTo().frame("mce_0_ifr");
		System.out.println(driver.findElement(By.xpath("//*[@id='tinymce']/p")).getText());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://demo.guru99.com/test/guru99home/");
		//Switch by name
		driver.switchTo().frame("a077aa5e");
		JavascriptExecutor js = (JavascriptExecutor)driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.tagName("a")));
		driver.findElement(By.tagName("a")).click();
	}
}
