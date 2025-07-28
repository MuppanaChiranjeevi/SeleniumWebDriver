package videos41;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program90 {

	@Test
	public void test_DDT() throws IOException, InterruptedException {
		
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
		Properties properties = new Properties();
		properties.load(file);
		String url = properties.getProperty("appurl");
		
		WebDriver driver = new ChromeDriver();
	    driver.navigate().to(url);
        Assert.assertEquals(driver.getTitle(), "Login - VWO");
        Assert.assertEquals(driver.getCurrentUrl(), "https://app.vwo.com/#/login");
        
        String filePath = System.getProperty("user.dir")+"\\testdata\\MOCK_DATA.xlsx";
		int rows = ExcelUtils.getRowCount(filePath, "MOCK_DATA");
		int cols = ExcelUtils.getColCount(filePath, "MOCK_DATA", 0);
		System.out.println("Total Rows: "+rows);
		System.out.println("Total Cols: "+cols);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		int count=0;
		for(int r=1;r<=rows;r++) {
			String email = ExcelUtils.getCellData(filePath, "MOCK_DATA", r, 0);
			String password = ExcelUtils.getCellData(filePath, "MOCK_DATA", r, 1);
			
			driver.findElement(By.id("login-username")).sendKeys(email);
	        driver.findElement(By.name("password")).sendKeys(password);
	        driver.findElement(By.id("js-login-btn")).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("notification-box-description")));

	        WebElement error_message = driver.findElement(By.className("notification-box-description"));
	        if(error_message.isDisplayed()) {
	        	    count++;
				System.out.println(count+" Login Failed");
				ExcelUtils.setCellData(filePath, "MOCK_DATA", r, 2, "Fail");
				ExcelUtils.fillRedColor(filePath, "MOCK_DATA", r, 2);
	        }
	        driver.findElement(By.id("login-username")).clear();
		}
        
        

  
        
      
        file.close();

	        
	}

}
