package videos43;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Program110 {

    @Test
    public void testWithHardAssertions() {
        System.out.println("Starting testWithHardAssertions...");

        // Hard Assertion - Test stops on failure
        String actualTitle = "Dashboard";
        String expectedTitle = "Home";
        Assert.assertEquals(actualTitle, expectedTitle, "Hard Assert Failed: Title mismatch");

        System.out.println("This line will NOT be executed if assertion fails.");
    }

    @Test
    public void testWithSoftAssertions() {
        System.out.println("Starting testWithSoftAssertions...");

        SoftAssert softAssert = new SoftAssert();

        // 1st soft assert - fails
        String actualTitle = "Dashboard";
        String expectedTitle = "Home";
        softAssert.assertEquals(actualTitle, expectedTitle, "Soft Assert Failed: Title mismatch");

        // 2nd soft assert - passes
        softAssert.assertTrue(10 > 5, "Soft Assert Failed: 10 is not greater than 5");

        // 3rd soft assert - fails
        String middleName = "Smith";
        softAssert.assertNull(middleName, "Soft Assert Failed: Middle name should be null");

        System.out.println("All soft assertions executed. Collecting results...");

        // Collect all soft assert failures at once
        softAssert.assertAll();
    }
}
