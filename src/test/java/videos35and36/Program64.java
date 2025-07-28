package videos35and36;

import java.time.Duration;
import java.util.Set;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program64 {

	@Test
	public void test_TabsWindows(){
		
		WebDriver driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.opencart.com/");
		
		//selenium 4.0
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://demo.applitools.com/");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Set<String> windowHandles = driver.getWindowHandles();
		
		System.out.println(windowHandles.size());

	

	}
}
