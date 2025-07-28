package videos45;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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

public class Program122 {
	
	WebDriver driver;
	WebDriverWait wait;
	String filePath = System.getProperty("user.dir")+"\\testdata\\emails_passwords.xlsx";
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

	
	 @DataProvider(name="logindata")
	 public Object[][]  loginDataProvider() throws IOException {
		 FileInputStream fileInputStream = new FileInputStream(filePath);
		 XSSFWorkbook wb = new XSSFWorkbook(fileInputStream);
		 XSSFSheet sheet = wb.getSheet("Sheet1");
		 int rows = sheet.getLastRowNum();  // Actual data rows (excluding header) // Skips header
		 int cols = sheet.getRow(0).getLastCellNum();
		 System.out.println(rows+" "+cols); 
		 Object[][] data = new Object[rows][cols];
		 for(int r=1;r<=rows;r++) { // Start from 1 to skip header
			 for(int c=0;c<cols;c++) {
				 data[r-1][c] =sheet.getRow(r).getCell(c).toString();
			 }
		 }
		 wb.close();
		 fileInputStream.close();
		 return data;

	    }
}
