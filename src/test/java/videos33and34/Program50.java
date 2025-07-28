package videos33and34;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Program50 {
	@Test
	public void test_datePicker() throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		
		String reqYear = "2021";
		String reqMonth = "October";
		String reqDate = "20";
		selectDate(driver,reqYear,reqMonth,reqDate);
		
	}
	public static void selectDate(WebDriver driver,String reqYear,String reqMonth,String reqDate) {
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.findElement(By.id("datepicker2")).click();
		WebElement year = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[title='Change the year']")));
		Select yearDropdown = new Select(year);
		yearDropdown.selectByVisibleText(reqYear);
		
		Month expMonth = convertMonth(reqMonth.toUpperCase());
		while(true){
			String displayMonth = driver.findElement(By.xpath("//*[@title='Change the month']/option[@selected='selected']")).getText();
			Month currentMonth = convertMonth(displayMonth.toUpperCase());
			int res = expMonth.compareTo(currentMonth);
			if(res>0) {
				driver.findElement(By.xpath("//a[@title='Show the next month']")).click();
			}
			else if(res<0) {
				driver.findElement(By.xpath("//a[@title='Show the previous month']")).click();
			}
			else {
				break;
			}
			
		}
		List<WebElement> dates = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class=\"datepick-month\"]//table/tbody/tr/td/a")));
		
		for(WebElement date:dates) {
			if(date.getText().equals(reqDate)) {
				date.click();
				break;
			}
		}
	}

	private static Month convertMonth(String reqMonth) {
		HashMap<String, Month> monthMap = new HashMap<String, Month>();
		monthMap.put("JANUARY", Month.JANUARY);
		monthMap.put("FEBRUARY", Month.FEBRUARY);
		monthMap.put("MARCH", Month.MARCH);
		monthMap.put("APRIL", Month.APRIL);
		monthMap.put("MAY", Month.MAY);
		monthMap.put("JUNE", Month.JUNE);
		monthMap.put("JULY", Month.JULY);
		monthMap.put("AUGUST", Month.AUGUST);
		monthMap.put("SEPTEMBER", Month.SEPTEMBER);
		monthMap.put("OCTOBER", Month.OCTOBER);
		monthMap.put("NOVEMBER", Month.NOVEMBER);
		monthMap.put("DECEMBER", Month.DECEMBER);
		
		Month month = monthMap.get(reqMonth);
		if(month == null) {
			System.out.println("Invalid Month");
		}
		return month;
	}

}
