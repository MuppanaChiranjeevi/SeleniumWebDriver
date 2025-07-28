package videos42;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Program99 {
	/*
	 * A TestNG XML file, typically named testng.xml, is a configuration file used by the TestNG testing framework in Java.
	 * It define how test classes and methods should be executed. 
	 * It provides a flexible way to organize, group, and run test cases without hardcoding them into Java code.
	 * 
	 * <suite>	The root element of the TestNG XML file. 
	 * 			It represents an entire test suite and can contain one or more <test> tags. 
	 * 			Attributes like name, parallel and thread-count are defined here.
	 * name attribute	Gives the suite a name.
	 * <test>	Represents a test block within a suite. A suite can have multiple tests. 
	 * 			It often has a name attribute and can contain <classes>, <packages>, <groups>, and <parameter> tags.
	 * <classes> Contains one or more <class> tags.
	 * <class>	Specifies a Java class containing TestNG test methods. 
	 * 			The name attribute should be the fully qualified name of the class (including the package).
	 * <methods> (Optional, nested within <class>) Used to include or exclude specific methods from a class. 
	 * 			It contains <include> or <exclude> tags.
	 * <groups>: (Optional, nested within <test>) Used to include or exclude groups of tests. 
	 * 			 It contains a <run> tag, which then contains <include> or <exclude> tags for group names.
	 * <parameter>: (Optional, nested within <test> or <suite>) Used to define parameters that can be passed to test methods using the @Parameters annotation.
	 */
  WebDriver driver;
  @Test(priority = 1)
  public void test_OrangeHRM() {
	 driver = new ChromeDriver();
	 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 driver.manage().window().maximize();
  }
  @Test(priority = 2)
  public void test_Logo() throws InterruptedException {
	  Thread.sleep(3000);
	  boolean status = driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	  System.out.println("Display Status: "+status);

  }
  @Test(priority = 3)
  public void test_Login() throws InterruptedException {
	  driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
	  driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
	  driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	  Thread.sleep(3000);
	  
  }
  @Test(priority = 4)
  public void test_closeApp() {
	 driver.quit();
	  
  }
}
