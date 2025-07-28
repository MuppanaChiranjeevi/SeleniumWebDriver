package videos35and36;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program62 {
    @Test
	public void test_KeyBoardActions() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://platform.text.com/tools/diff-checker");
		driver.findElement(By.xpath("(//textarea)[1]")).sendKeys(Keys.SHIFT+"Welcome to KeyBoard Actions"+Keys.ENTER);
		
		Actions actions = new Actions(driver);
		//ctrl+A
		actions.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		//ctrl+C
		actions.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		// tab
		actions.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		//ctrl+V
		actions.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		
		//Enter
		actions.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		
		String txt = driver.findElement(By.xpath("(//textarea)[2]")).getText();
		System.out.println(txt);
		
		Assert.assertEquals(txt, "WELCOME TO KEYBOARD ACTIONS");
		
		//ctrl+shift+A
		actions.keyDown(Keys.CONTROL).keyDown(Keys.SHIFT).sendKeys("a").keyUp(Keys.SHIFT).keyUp(Keys.CONTROL).perform();
	}
}
