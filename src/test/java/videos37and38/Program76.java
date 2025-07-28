package videos37and38;


import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

//https://peter.sh/experiments/chromium-command-line-switches/#password-store
public class Program76 {
	
    @Test
    public void test_incognitoMode()  {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito"); // Launch Chrome in incognito mode
        options.addArguments("--start-maximized"); // Optional: start maximized
        
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        
        String title = driver.getTitle();
        System.out.println("Page title: " + title);

        Assert.assertEquals(title, "CURA Healthcare Service", "Title does not match expected value!");

       

    }
}
