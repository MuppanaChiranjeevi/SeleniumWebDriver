package videos37and38;


import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program74 {
	/*
	 * SSL Certificate = Secure Socket Layer Certificate
	 * SSL (Secure Sockets Layer) certificates are used to establish a secure, encrypted connection between 
	 * a client (like your browser) and a server (like a website).
	 */
    @Test
    public void test_SSL()  {
        ChromeOptions options = new ChromeOptions();
        
        options.setAcceptInsecureCerts(true);  //accepts SSL certificates
        // options.setCapability("acceptInsecureCerts", true);
        
        //options.addArguments("window-size=1920,1080");  //// Set window size to 1920x1080
        options.addArguments("window-size=1200,600");     //// Set window size to 1200x600
        
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://expired.badssl.com/");
        
        String title = driver.getTitle();
        System.out.println("Page title: " + title);

        Assert.assertEquals(title, "expired.badssl.com", "Title does not match expected value!");

       

    }
}
