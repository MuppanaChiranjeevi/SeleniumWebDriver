package videos27and28;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program29 {
	@Test
	public void test_handleWindows() {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://the-internet.herokuapp.com/windows");
		driver.findElement(By.linkText("Click Here")).click();
		
		Set<String> windowIDs = driver.getWindowHandles();
		//Approach 1
		List<String> windowIdsList = new ArrayList<>(windowIDs);
		String parentId = windowIdsList.get(0);
		String childId = windowIdsList.get(1);
		
		System.out.println(driver.getTitle());
		
		driver.switchTo().window(childId);
		
		System.out.println(driver.getTitle());
		
		driver.switchTo().window(parentId);
		
		System.out.println(driver.getTitle());
		
		
	}

}
