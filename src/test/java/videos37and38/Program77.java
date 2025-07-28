package videos37and38;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

/*
 * using CRX Extractor/Downloader, you can download .crx files of public extensions/plugins from the 
 * Chrome Web Store or Microsoft Edge Add-ons Store. 
 * 🔹 Chrome Web Store
 * (https://chrome.google.com/webstore)
 * 🔹 Microsoft Edge Add-ons Store
 * (https://microsoftedge.microsoft.com/addons)
 */
public class Program77 {
	
    @Test
    public void test_EnableExtensions()  {
    		EdgeOptions edgeOptions=new EdgeOptions();

        edgeOptions.addArguments("--incognito");

        edgeOptions.addExtensions(new File("C:\\Users\\Chiranjeevi\\Downloads\\crx\\AdBlock.crx"));

        WebDriver driver=new EdgeDriver(edgeOptions);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://text-compare.com/");
        

    }
}


