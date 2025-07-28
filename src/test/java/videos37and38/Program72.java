package videos37and38;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program72 {
    @Test
    public void test_Screenshots() throws InterruptedException, IOException {
        
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");
        driver.manage().window().maximize();
        
        // capture screenshot of specific element
        WebElement logo = driver.findElement(By.xpath("//a[@id='nava']/img"));
        File sourceFile = logo.getScreenshotAs(OutputType.FILE);


        File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots2","logo2.png");
        sourceFile.renameTo(targetFile);
    }
}
