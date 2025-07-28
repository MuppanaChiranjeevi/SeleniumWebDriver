package videos33and34;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Program47 {
	@Test
	public void test_dynamicPagination() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://demo.opencart.com.gr/admin/index.php");
		WebElement username = driver.findElement(By.id("input-username"));
		username.clear();
		username.sendKeys("demo");
		WebElement password = driver.findElement(By.id("input-password"));
		password.clear();
		password.sendKeys("demo");
		
		driver.findElement(By.cssSelector("[type=\"submit\"]")).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@id=\"menu-customer\"]"))).click();		
		driver.findElement(By.xpath("//li[@id=\"menu-customer\"]/ul/li[1]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class=\"table-responsive\"]")));

		String results = driver.findElement(By.xpath("//div[contains(text(),'Showing')]")).getText();
		// Showing 2101 to 2108 of 2108 (106 Pages)
		System.out.println("Result: "+results);
		int startIndex = results.indexOf('(');
	    int endIndex = results.indexOf(')');
	     
	    Integer value = Integer.parseInt(results.substring(startIndex+1, endIndex).split(" ")[0]);
	    System.out.println("Total Pages: "+value);
	  //ul[@class='pagination']/li/*[text()='1']
	    
	    int count =0;
	    for(int i = 1;i<=5;i++) {
	    	    driver.findElement(By.xpath("//ul[@class='pagination']/li/*[text()='"+i+"']")).click();
	    	    int rowcount = driver.findElements(By.xpath("//table[@class=\"table table-bordered table-hover\"]/tbody/tr")).size();
	    	    for(int j =1;j<=rowcount;j++) {
	    	       String CustName = driver.findElement(By.xpath("//table[@class=\"table table-bordered table-hover\"]/tbody/tr["+j+"]/td[2]")).getText();
	    	       String eMail = driver.findElement(By.xpath("//table[@class=\"table table-bordered table-hover\"]/tbody/tr["+j+"]/td[3]")).getText();
	    	       System.out.println("Customer Name: "+CustName+"\tEmailId: "+eMail);
	    	       count++;
	    	    }
	    }
		
	    System.out.println("Total Num of rows: "+count);
	    
	    driver.quit();
		
	}

}
