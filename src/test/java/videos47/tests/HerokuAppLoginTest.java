package videos47.tests;



import org.testng.Assert;
import org.testng.annotations.Test;

import videos47.base.BaseTest;
import videos47.pages.HerokuAppLoginPage;
import videos47.pages.HerokuAppSecurePage;

public class HerokuAppLoginTest extends BaseTest{
    private HerokuAppLoginPage loginPage;
    private HerokuAppSecurePage securePage;

    @Test
    public void testSuccessfulLogin() {
    	    loginPage =  new HerokuAppLoginPage(driver);
    	    loginPage.navigateTo();
        loginPage.login("tomsmith", "SuperSecretPassword!");
        securePage =  new HerokuAppSecurePage(driver);
        Assert.assertTrue(securePage.getFlashMessage().contains("You logged into a secure area!"),
                "Success message not displayed");
        Assert.assertEquals(securePage.getHeaderText(), "Secure Area", "Header text incorrect");
        Assert.assertTrue(securePage.isLogoutButtonDisplayed(), "Logout button not displayed");
        System.out.println("Login Success");
    }

    @Test
    public void testInvalidLogin() {
    	    loginPage =  new HerokuAppLoginPage(driver);
    	    loginPage.navigateTo();
        loginPage.login("invalid_user", "wrong_password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Your username is invalid!"),
                "Error message incorrect");
        System.out.println("Login Failed");
    }

}