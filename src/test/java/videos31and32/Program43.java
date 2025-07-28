package videos31and32;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Program43 {
	
	@Test
	public void test_multiSelectDropdown() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://testautomationpractice.blogspot.com/?m=1");
		WebElement multiSelect = driver.findElement(By.id("colors"));

        Select select = new Select(multiSelect);
        // Check if it's a multi-select dropdown
        if (select.isMultiple()) {
            // Select multiple options
            select.selectByVisibleText("Blue");
            select.selectByValue("white");
            select.selectByIndex(2); 
            select.selectByIndex(3); 
        
        List<WebElement> selectedOptions = select.getAllSelectedOptions();
        System.out.println("Selected options:");
        for (WebElement option : selectedOptions) {
            System.out.println(option.getText());
        }
        }
        else {
            System.out.println("This is not a multi-select dropdown.");
        }

	}

}
