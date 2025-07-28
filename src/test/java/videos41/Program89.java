package videos41;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program89 {
	/*
	 *  A .properties file is commonly used to store configuration data like URLs, browser types, usernames, 
	 *  passwords, or locators, making your automation framework more flexible and maintainable.
	 *  Common data required for multiple test cases will be maintained in .properties file.
	 *  Properties file should not have duplicate keys
	 *  
	 *   Benefits
	 *   Centralized config management.
	 *   Easier to switch environments (Dev, QA, Prod).
	 *   Easy to update test parameters without code changes.
	 */
	@Test
	public void test_readingProperties() throws IOException, InterruptedException {
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
		Properties properties = new Properties();
		properties.load(file);
		String url = properties.getProperty("appurl");
	    String mail = properties.getProperty("email");
	    String pwd = properties.getProperty("password");
	    
		    WebDriver driver = new ChromeDriver();
		    driver.navigate().to(url);

	        Assert.assertEquals(driver.getTitle(), "Login - VWO");
	        Assert.assertEquals(driver.getCurrentUrl(), "https://app.vwo.com/#/login");

	        driver.findElement(By.id("login-username")).sendKeys(mail);
	        driver.findElement(By.name("password")).sendKeys(pwd);
	        driver.findElement(By.id("js-login-btn")).click();
	        
	        //get all keys from .properties file
	        Set<String> keys = properties.stringPropertyNames();
	        System.out.println(keys);
	        
	        Set<Object> keys1 = properties.keySet();
	        System.out.println(keys1);
	        
	      //get all values from .properties file
	        Collection<Object> values = properties.values();
	        System.out.println(values);
	        
	        Thread.sleep(5000);
	        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"));
	        file.close();
	}

}
