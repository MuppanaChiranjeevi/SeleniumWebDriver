package videos45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Program121 {
//https://tutorialsninja.com/demo/index.php?route=account/login
	//chiru@gmail.com
	//test@123
	
	WebDriver driver;
	WebDriverWait wait;
	@BeforeClass
	public void setUp() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
	}
	@Test(dataProvider = "logindata")
	public void testLogin(String email, String password) {
		try {
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.findElement(By.id("input-email")).sendKeys(email);
		driver.findElement(By.id("input-password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value=\"Login\"]")).click();
		boolean status =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='alert alert-danger alert-dismissible']"))).isDisplayed();
		Assert.assertTrue(status);
		}

		catch (Exception e) {
			boolean status1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[normalize-space()='My Account']"))).isDisplayed();
			System.out.println("Login Success for: "+email);
			driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
			driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
			Assert.assertTrue(status1);
		}
	}
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	// @DataProvider annotation is used to supply test data to a test method. 
	// The indices parameter in the @DataProvider annotation allows you to specify which rows of the data you want to use when running the test.
	 @DataProvider(name="logindata", indices = {0,5,10,15,18})
	 public Object[][]  loginDataProvider() {
	        return new Object[][]{
	             	{"chiru@gmail.com","test@123"},
	             	{"wnewcomen0@youtube.com", "tH0>Nn<sjO7\""},
	                {"lespinal1@360.cn", "vI3+m%N0,"},
	                {"jfolke2@i2i.jp", "uB3)+wt@%>3mM*"},
	                {"sconrart3@networksolutions.com", "bL7&kvLkNa@"},
	                {"gdixsee4@amazon.co.uk", "dW1\\C#1IBsz(m8`#"},
	                {"kfevier5@infoseek.co.jp", "dA5)X(t?OzX"},
	                {"dseater6@phoca.cz", "mG6_3&+M4c#&m"},
	                {"bquick7@stanford.edu", "oF2%cH&VpYEI&B,0"},
	                {"sdevas8@marketwatch.com", "fX0$LUggUC~h9Q!"},
	                {"shield@gmail.com","abc@123"},
	                {"gkrystof9@examiner.com", "vR1*\"=#=4A{KGCz"},
	                {"ebohla@cyberchimps.com", "uZ2?v7kzkXX6+"},
	                {"pduiganb@hibu.com", "dV4?MmiMA4S'1"},
	                {"tferoc@myspace.com", "sG0,P$0RS{6{"},
	                {"mthomassind@upenn.edu", "oL5{,#.|PiA"},
	                {"rlavendere@indiatimes.com", "zX1/RixQS"},
	                {"tirdalef@homestead.com", "yQ4!\\L_Z0kJ=FJv5"},
	                {"kpt@gmail.com","test@123"},
	                {"dingerg@wunderground.com", "fR3>6\"XBnKm+R2!"},
	                {"gburnsellh@forbes.com", "dY4#DQRk$CkLHrga"},
	                {"ofaroi@harvard.edu", "cI5??K(*OfK"},
	                {"dbatistej@techcrunch.com", "tF8*'u$$d&v"}

	        };


	    }
}
