package videos23and24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program14 {
	/* xpath with inner text method --> text()
	 * we can find the element by using inner text method 
	 * Syntax:- //element[text()='value']
	 */
	@Test
	public void test_textMethod() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://katalon-demo-cura.herokuapp.com/");
		driver.findElement(By.xpath("//*[text()='Make Appointment']")).click();
		driver.findElement(By.xpath("//h2[text()='Login']")).isDisplayed();
		System.out.println(driver.findElement(By.className("lead")).getText());
		
		
		
		
	}

}
