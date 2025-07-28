package videos44;

import org.testng.annotations.Test;

public class Program116 {

    @Test(groups = "init",priority = 1)
    public void startServer() {
        System.out.println("Start server");
    }

    @Test(groups = "init",priority = 2)
    public void connectToDB() {
        System.out.println("Connect to database");
    }
    @Test(groups = {"init","sanity"},priority = 3)
    public void sanityCase() {
        System.out.println("Sanity Test case");
    }

    @Test(dependsOnGroups = {"init"})
    public void runTests() {
        System.out.println("Running actual tests after setup");
    }
}

