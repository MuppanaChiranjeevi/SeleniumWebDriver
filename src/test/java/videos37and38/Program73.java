package videos37and38;


import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program73 {
	// using methods in ChromeOptions class we can control browser specific settings
	// ChromeDriver --> ChromeOptins
	// EdgeDriver --> EdgeOptins
	// Headless testing allows you to run tests without launching a visible browser window.
	// This is especially useful for environments like:
	//  ✅ CI/CD pipelines (e.g., Jenkins, GitHub Actions, GitLab CI)
	//		 No GUI is needed, making it perfect for Jenkins, GitHub Actions, GitLab CI, etc.		
	//  ✅ Docker containers
	//  ✅ Remote servers or VMs without a GUI
	//  ✅ Faster test execution and reduced resource usage
	
	/*
	❌ Disadvantages of Headless Testing (Simple)
	Can't See the Browser
		You don’t see what’s happening, so debugging is harder.

	Different Behavior
		Some things might work differently than in a real browser (like animations or layouts).

	Harder to Test UI
		Not good for checking how things look on the screen.

	Extra Work for Debugging
		You need to add screenshots or logs to understand test failures.

	Some Features Don’t Work Well\
		Hover effects, drag-and-drop, or pop-ups may not work correctly.

	Limited for Visual Testing
		You can't check if buttons are mis-aligned or colors are wrong easily.

	*/
	
	// https://peter.sh/experiments/chromium-command-line-switches/#password-store
	
    @Test
    public void test_Headless_Testing()  {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");
        
        String title = driver.getTitle();
        System.out.println("Page title: " + title);

        Assert.assertEquals(title, "STORE", "Title does not match expected value!");

        driver.quit();


    }
}
