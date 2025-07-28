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

public class Program71 {
    @Test
    public void test_Screenshots() throws InterruptedException, IOException {
        
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        
        // capture screenshot of specific section
        WebElement Featured_products = driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
        File sourceFile = Featured_products.getScreenshotAs(OutputType.FILE);
        
       // Create Screenshots directory if it doesn't exist
        File screenshotsDir = new File(System.getProperty("user.dir") + "\\Screenshots2");
        if (!screenshotsDir.exists()) {
            screenshotsDir.mkdir();
        }

        File targetFile = new File(screenshotsDir, "Featured_products.png");
        sourceFile.renameTo(targetFile);
    }
}
