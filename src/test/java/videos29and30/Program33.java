package videos29and30;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;


public class Program33 {
	@Test
	public void test_checkbox() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1)select specific checkbox
		WebElement sunday = driver.findElement(By.cssSelector("#sunday"));
        sunday.click(); //select 
        sunday.click(); //unselect
		
        //2)select all check boxes
        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        
        //select all
        for(int i=0;i<checkboxes.size();i++) {
        	    checkboxes.get(i).click();
        }
        //unselect all
        for(WebElement checkbox : checkboxes) {
          	checkbox.click();
        }
        
        //3)select last 3 checkboxes
        // total checkboxes - No.of checkboxes want to select = starting idex
        // 7 - 3  = 4
        for(int i=4;i<checkboxes.size();i++) {
    	    checkboxes.get(i).click();
        }
        
        //4)select first 3 checkboxes
        for(int i=0;i<3;i++) {
    	    checkboxes.get(i).click();
        }
        
        Thread.sleep(3000);
        
        //5)unselect only slected checkboxes
        for(WebElement checkbox : checkboxes) {
        if(checkbox.isSelected()) {  	
        		checkbox.click();
        }
        
        
        }
	}

}
