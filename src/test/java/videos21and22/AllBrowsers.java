package videos21and22;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
//import org.openqa.selenium.safari.SafariDriver;

public class AllBrowsers {
	 /*
    -> SearchContext(I)
    -> WebDriver(I)
    -> RemoteWebDriver(C)
    -> ChromiumDriver(C)(ChromeDriver(C), EdgeDriver(C)), FirefoxDriver(C), SafariDriver(C), InternetExplorerDriver(C)
    */
	/*
	To duplicate a line in Eclipse, you can use the following shortcut:
		On Windows
		Place the cursor on the line you want to duplicate.
		Press Ctrl + Alt + Down Arrow to duplicate the line below.
		If you want to duplicate the line above, press Ctrl + Alt + Up Arrow.
	*/

	public static void main(String[] args) {
		
		
		// Browser Launch
		ChromeDriver chromeDriver = new ChromeDriver();
		
		//Recommended
		WebDriver driver1 = new ChromeDriver();
		WebDriver driver2 = new EdgeDriver();
		WebDriver driver4 = new FirefoxDriver();
		WebDriver driver5 = new InternetExplorerDriver();
//		WebDriver driver3 = new SafariDriver();
		
		System.out.println("All Browsers Launched Successfully");
		
		chromeDriver.quit();
		driver1.quit();
		driver2.quit();
		driver4.quit();
		driver5.quit();
		

	}

}
