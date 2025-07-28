package videos44;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Program114 {
	/*
	 * alwaysRun: If set to true, the test method runs even if its dependencies fail
	 */

    @Test
    public void openBrowser() {
        System.out.println("Open Browser");

        Assert.fail("Browser failed to open");
    }

    @Test(dependsOnMethods = {"openBrowser"},alwaysRun = true)
    public void login() {
        System.out.println("Login to Application");
        Assert.fail("login failed");
    }

    @Test(dependsOnMethods = {"login","openBrowser"},alwaysRun = true)
    public void accessDashboard() {
        System.out.println("Access Dashboard");
    }
}

