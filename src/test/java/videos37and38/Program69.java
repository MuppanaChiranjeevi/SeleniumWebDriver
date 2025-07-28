package videos37and38;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program69 {
	@Test
	public void test_Screenshots() throws InterruptedException {
		
		WebDriver driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://awesomeqa.com/ui/");
		driver.manage().window().maximize();
		
		// full page screenshot
		TakesScreenshot ts = (TakesScreenshot) driver;
		File sourceFile = ts.getScreenshotAs(OutputType.FILE); // captures screenshot and stores somewhere in memory, we don't know where it is stored
		
		File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\fullpage.png");
		
		sourceFile.renameTo(targetFile);  // copy source to target
		
		
	}

}
