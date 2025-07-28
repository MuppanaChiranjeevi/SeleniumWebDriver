package videos47.tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import videos47.base.BaseTest;
import videos47.pages.OrangeHRMLoginPage;

public class OrangeHRMLoginTest extends BaseTest {
	OrangeHRMLoginPage loginPage ;
    @Test(priority=2)
    public void validLoginTest()  {
    	    loginPage = new OrangeHRMLoginPage(driver);
        try {
        	loginPage.navigateToLoginPage("https://opensource-demo.orangehrmlive.com");
        Thread.sleep(3000);
        loginPage.login("Admin", "admin123");
        Thread.sleep(3000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "Login failed or dashboard not reached");
        System.out.println("Login Success");
    }
    @Test(priority=1)
    public void inValidLoginTest()  {
        loginPage = new OrangeHRMLoginPage(driver);
        try {
        	loginPage.navigateToLoginPage("https://opensource-demo.orangehrmlive.com");
        loginPage.login("Admin", "admin");
        Thread.sleep(3000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        Assert.assertTrue(loginPage.errorDisplay(), "Login Passed");
        System.out.println("Login Fail");
    }
}
