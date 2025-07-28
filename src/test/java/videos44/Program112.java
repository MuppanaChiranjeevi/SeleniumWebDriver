package videos44;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Program112 {

    @Test
    public void openBrowser() {
        System.out.println("Open Browser");

        //Assert.fail("Browser failed to open");
    }

    @Test(dependsOnMethods = {"openBrowser"})
    public void login() {
        System.out.println("Login to Application");
        //Assert.fail("login failed");
    }

    @Test(dependsOnMethods = {"login","openBrowser"})
    public void accessDashboard() {
        System.out.println("Access Dashboard");
    }
}

