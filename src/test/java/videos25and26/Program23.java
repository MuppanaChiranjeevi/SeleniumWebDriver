package videos25and26;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program23 {

	@Test
	public void test_quit_close() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
		driver.findElement(By.partialLinkText("OrangeHRM")).click();
		Thread.sleep(3000);
		

//		driver.close();  // Close the current browser window
		driver.quit();  // Close all the browser windows and end the session
}
}