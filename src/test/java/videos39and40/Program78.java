package videos39and40;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Program78 {
	/*
	 * status code is greater than or equal to 400 it is a broken link else not a broken link
	 * If status code ≥ 400, it's a broken link.
	 * If status code < 400, it's not a broken link.
	 */
	
    @Test
    public void test_BrokenLinks() {


        WebDriver driver=new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("http://www.deadlinkcity.com/");
        
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links: "+links.size());
        int noOfBrokenLinks = 0;
        for(WebElement link:links) {
           String hrefValue = link.getAttribute("href");
           if(hrefValue == null || hrefValue.isEmpty()) 
           {
        	     System.out.println("Not Possible to check");
        	     continue;
           }
           try {
           URL url = new URL(hrefValue);
           HttpURLConnection connection = (HttpURLConnection) url.openConnection(); //open connection to server
           connection.connect(); //connects to server and sends request to the server
           
           if(connection.getResponseCode()>=400) {
        	   		System.out.println(hrefValue+"===> Broken Link");
        	   		noOfBrokenLinks++;
           }
           else {
        	   		System.out.println(hrefValue+"===> Not a Broken link");
        	   
           }
           }
           catch(Exception e) {
        	   		System.out.println(e.getMessage());
        	   
           }
           
        	   
        }
        System.out.println(noOfBrokenLinks);
        

    }
}


