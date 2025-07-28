package videos27and28;

import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program27 {
	
	@Test
	public void test_navigate() throws MalformedURLException {
		
		WebDriver driver = new ChromeDriver();
		//driver.get("https://demo.applitools.com/");  // accepts the url only in the string format
		driver.navigate().to("https://demo.applitools.com/");  // accepts the url in string format as well as java.net.URL object format
		
		URL myurl = new URL("https://katalon-demo-cura.herokuapp.com/"); //URL Object
		driver.navigate().to(myurl);
		
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		driver.navigate().refresh();
		
		driver.quit();
	}

}
