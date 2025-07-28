package videos37and38;


import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program75 {
    @Test
    public void test_DisableAutomatedMessage()  {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("window-size=1024,768");
        options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
        // disable the "Chrome is being controlled by automated test software" message using this line:
        
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://awesomeqa.com/ui/");
        
        String title = driver.getTitle();
        System.out.println("Page title: " + title);

        Assert.assertEquals(title, "Your Store", "Title does not match expected value!");

       

    }
}
