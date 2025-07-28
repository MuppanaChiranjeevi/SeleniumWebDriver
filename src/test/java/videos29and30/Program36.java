package videos29and30;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program36 {

	/*
	 * We have to pass username and password along with url which is called as Injection process.
	 * We have to inject username and password inside the url so that we can avoid authenticated pop up.
	 * Syntax:- https://username:password@url
	 */
	@Test
	public void test_authenticated_pop() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/basic_auth");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
	}
}
