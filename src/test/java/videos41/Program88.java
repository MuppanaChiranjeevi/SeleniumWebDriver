package videos41;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Program88 {
	@Test
	public void test_SimpleIntrest() throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		String filePath = System.getProperty("user.dir")+"\\testdata\\Simple_Interest_Test_Data.xlsx";
		int rows = ExcelUtils.getRowCount(filePath, "Sheet1");
		int cols = ExcelUtils.getColCount(filePath, "Sheet1", 0);
		System.out.println("Total Rows: "+rows);
		System.out.println("Total Cols: "+cols);
		driver.findElement(By.cssSelector("[aria-label=\"No thanks\"]")).click();
		for(int r=1;r<=rows;r++) {
			// read data from excel
			String Principal = ExcelUtils.getCellData(filePath, "Sheet1", r, 0);
			String Rate_Of_Intrest = ExcelUtils.getCellData(filePath, "Sheet1", r, 1);
			String Tenure = ExcelUtils.getCellData(filePath, "Sheet1", r, 2);
			String TenurePeriod = ExcelUtils.getCellData(filePath, "Sheet1", r, 3);
			String Frequency = ExcelUtils.getCellData(filePath, "Sheet1", r, 4);
			String ExpMaturity = ExcelUtils.getCellData(filePath, "Sheet1", r, 5);
			
			// pass above data to application
			driver.findElement(By.id("principal")).sendKeys(Principal);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(Rate_Of_Intrest);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(Tenure);
			Select dropdown1 = new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			dropdown1.selectByVisibleText(TenurePeriod);
			Select dropdown2 = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			dropdown2.selectByVisibleText(Frequency);
			driver.findElement(By.xpath("//div[@class='CTR PT15']/a[1]")).click();
			Thread.sleep(2000);
			
			String MaturityValue = driver.findElement(By.xpath("//div[@class='PR20 PT5']/span[2]")).getText();
			if(Double.parseDouble(ExpMaturity) == Double.parseDouble(MaturityValue)) {
				System.out.println("Passed");
				ExcelUtils.setCellData(filePath, "Sheet1", r, 7, "Pass");
				ExcelUtils.fillGreenColor(filePath, "Sheet1", r, 7);
			}
			else {
				System.out.println("Failed");
				ExcelUtils.setCellData(filePath, "Sheet1", r, 7, "Fail");
				ExcelUtils.fillRedColor(filePath, "Sheet1", r, 7);
			}
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@class='CTR PT15']/a[2]")).click();
			Thread.sleep(2000);
		}
		driver.quit();
	}

}
