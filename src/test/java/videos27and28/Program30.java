package videos27and28;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program30 {

	@Test
	public void test_handleWindows() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.partialLinkText("OrangeHRM")).click();
		
		Set<String> windowIds =driver.getWindowHandles();
		
		for(String wid:windowIds) {
			String title = driver.switchTo().window(wid).getTitle();
			System.out.println(title);
			if(title.contains("Human Resources")) {
			System.out.println(driver.getCurrentUrl());
			driver.close();
			}
		}
		
	}
}
