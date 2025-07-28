package videos27and28;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program31 {

	@Test
	public void test_handleWindows() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://letcode.in/window");
		driver.findElement(By.cssSelector("button[id='multi']")).click();
		
		Set<String> windowIds =driver.getWindowHandles();
		
		Iterator<String> itr = windowIds.iterator();
		

		for (int i=0; i< windowIds.size();i++) {
		String wid = itr.next();
		System.out.println(driver.switchTo().window(wid).getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.close();
		System.out.println("-----------------------------");
		}
	}
		
}

