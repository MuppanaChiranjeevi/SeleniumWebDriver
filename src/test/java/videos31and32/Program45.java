package videos31and32;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program45 {

	@Test
	public void test_static_webtables() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement tableElement   = driver.findElement(By.xpath("//table[@name='BookTable']"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", tableElement);
	    
	    int rowSize = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("Total Number of Rows: "+rowSize);
		int colSize = driver.findElements(By.xpath("//table[@name='BookTable']//tr[2]/td")).size();
		System.out.println("Total Number of Columns: "+colSize);
		
		//Read data from specific row and column
		System.out.println("Book Name: "+driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]/td[1]")).getText());
		System.out.println("Subject: "+driver.findElement(By.xpath("//table[@name='BookTable']//tr[7]/td[3]")).getText());
		
		System.out.println("\n----------------------------------------------");
		
		// Print all the data in a table
		
		for(int i=1;i<=rowSize;i++) {
			for(int j=1;j<=colSize;j++) {
				if(i<2) {
					String value = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]/th["+j+"]")).getText();
					System.out.print(value+"\t");
				}
				else {
					String value = driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]/td["+j+"]")).getText();
					System.out.print(value+"\t");
				}
	
			}
			System.out.println("\n----------------------------------------------");
		}
		
		//Print book names whose author is Mukesh
		for(int r=2;r<=rowSize;r++) {
			String author = driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+r+"]/td[2]")).getText();
			if(author.equalsIgnoreCase("Mukesh")) {
				String bookName = driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+r+"]/td[1]")).getText();
				System.out.println(bookName+"-->"+author);
			}
		}
		// total price of all books
		Double totalPrice = 0.0;
		for(int r=2;r<=rowSize;r++) {
			String priceString = driver.findElement(By.xpath("//table[@name='BookTable']/tbody/tr["+r+"]/td[4]")).getText();
			totalPrice += Double.valueOf(priceString);
			 
		}
		System.out.println("Total Price of Books: "+totalPrice);  //7100
		
		driver.quit();
	}
}
