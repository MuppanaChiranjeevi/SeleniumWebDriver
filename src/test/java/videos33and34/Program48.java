package videos33and34;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program48 {
	@Test
	public void test_dynamicPagination() {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://testautomationpractice.blogspot.com/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//h2[text()='Pagination Web Table']")));
		
		int totalPages = Integer.parseInt(driver.findElement(By.xpath("//ul[@id=\"pagination\"]/li[last()]")).getText());
		System.out.println("Total Pages: "+totalPages);
		double totalprice =0.0;
		for(int i=1;i<=totalPages;i++) {
			driver.findElement(By.xpath("//ul[@id=\"pagination\"]/li["+i+"]")).click();
			int rowSize = driver.findElements(By.xpath("//table[@id=\"productTable\"]/tbody/tr")).size();
			int colSize = driver.findElements(By.xpath("//table[@id=\"productTable\"]/tbody/tr[1]/td")).size();
			System.out.println("PageNo: "+i);
			for(int k=1;k<=rowSize;k++) {
				for(int j=1;j<=colSize;j++) {
					if(j!=colSize) {
					   String value = driver.findElement(By.xpath("//table[@id=\"productTable\"]/tbody/tr["+k+"]/td["+j+"]")).getText();
					   System.out.print(value+"\t");
					   if(j==3) {
						   totalprice += Double.parseDouble(value.replace("$", ""));
					   }
					}
					else {
						driver.findElement(By.xpath("//table[@id=\"productTable\"]/tbody/tr["+k+"]/td["+j+"]/input")).click();
					}
				}
				System.out.println("\n----------------------------------");
			}
			System.out.println("\n\n\n");
			
		}
		System.out.println("totalprice: "+totalprice);
		driver.quit();
	}
}
