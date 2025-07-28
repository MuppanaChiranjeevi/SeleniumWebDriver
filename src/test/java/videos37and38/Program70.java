package videos37and38;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program70 {
    @Test
    public void test_Screenshots() throws InterruptedException, IOException {
        
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com/");
        driver.manage().window().maximize();
        
        // Create Screenshots directory if it doesn't exist
        File screenshotsDir = new File(System.getProperty("user.dir") + "\\Screenshots2");
        if (!screenshotsDir.exists()) {
            screenshotsDir.mkdir();
        }

        // Take full-page screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);

        File targetFile = new File(screenshotsDir, "fullpage2.png");
        Files.copy(sourceFile.toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

    }
}
