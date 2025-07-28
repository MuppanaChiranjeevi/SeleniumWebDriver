package videos37and38;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Program68 {
	// uploading and downloading files scenarios are not recommended by selenium
	@Test
	public void test_uploadFile() throws InterruptedException {
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		//single file upload
		driver.findElement(By.id("filesToUpload")).sendKeys("C:\\Users\\Chiranjeevi\\Downloads\\TestUpload1.txt");
		String fileName = driver.findElement(By.xpath("//ul[@id='fileList']/li")).getText();
		Assert.assertEquals(fileName, "TestUpload1.txt");
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		
		//multiple files upload
		String file1 = "C:\\Users\\Chiranjeevi\\Downloads\\TestUpload1.txt";
		String file2 = "C:\\Users\\Chiranjeevi\\Downloads\\TestUpload2.txt";
		driver.findElement(By.id("filesToUpload")).sendKeys(file1+"\n"+file2);
		
		Assert.assertEquals(driver.findElements(By.xpath("//ul[@id='fileList']/li")).size(),2,"Files not uploaded");
		// validate file names
		String fileName1 = driver.findElement(By.xpath("//ul[@id='fileList']/li[1]")).getText();
		String fileName2 = driver.findElement(By.xpath("//ul[@id='fileList']/li[2]")).getText();
		Assert.assertEquals(fileName1, "TestUpload1.txt");
		Assert.assertEquals(fileName2, "TestUpload2.txt");
		
	}

}
