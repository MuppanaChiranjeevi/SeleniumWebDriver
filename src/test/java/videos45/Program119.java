package videos45;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Program119 {

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("Logging in with username: " + username + " and password: " + password);
    }

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return new Object[][] {
            {"user1", "pass1"},
            {"user2", "pass2"},
            {"user3", "pass3"},
            {"user4", "pass4"},
            {"user5", "pass5"}
        };
    }
}
