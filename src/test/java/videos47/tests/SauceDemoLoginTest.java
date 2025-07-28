package videos47.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import videos47.base.BaseTest;
import videos47.pages.SauceDemoLoginPage;

public class SauceDemoLoginTest extends BaseTest{
	   SauceDemoLoginPage loginPage;
	   @Test
	    public void testSuccessfulLogin() {
		    loginPage = new SauceDemoLoginPage(driver);
	        loginPage.navigateToLoginPage(); 
	        
	        loginPage.login("visual_user", "secret_sauce");
	         Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Login failed or dashboard not reached");
	         System.out.println("Login Success");
	    }

	    @Test
	    public void testInvalidLogin() {
	    	    loginPage = new SauceDemoLoginPage(driver);
	        loginPage.navigateToLoginPage();

	        loginPage.enterUsername("invalid_user");
	        loginPage.enterPassword("wrong_password");
	        loginPage.clickLoginButton(); 

	        String actualErrorMessage = loginPage.getErrorMessage();
	        Assert.assertTrue(actualErrorMessage.contains("Epic sadface: Username and password do not match"), "Error message not as expected for invalid login.");
	        System.out.println("Login Failed");
	    }
}
