package videos43;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Program109 {
	/*
	 * Important:
			Always call softAssert.assertAll() at the end to aggregate results.
			Without assertAll(), even failed assertions will be ignored.
	 */
	/*
	 * 🔁 Hard Assertions vs Soft Assertions
			Feature --> Hard Assertions (Assert)	--> Soft Assertions (SoftAssert)
			Package	--> org.testng.Assert --> org.testng.asserts.SoftAssert
			Execution Flow --> Stops test execution immediately on failure --> Continues test execution even after a failure
			Use Case	Use --> when the next steps depend on a previous condition --> Use when you want to check multiple conditions together
			assertAll() Required? --> ❌ No	--> ✅ Yes, mandatory to report failures
			Test Result if assert fails --> Test fails immediately --> Test fails at the end only if assertAll() is called
			Ideal For --> Critical checks (e.g., login must pass before proceeding) --> Collecting all errors (e.g., verifying all fields on a form)
	 */

    @Test
    public void testSoftAssertions() {
        SoftAssert softAssert = new SoftAssert();

        // 1. assertEquals
        String actualTitle = "Dashboard";
        String expectedTitle = "Home";
        softAssert.assertEquals(actualTitle, expectedTitle, "Titles did not match");

        // 2. assertNotEquals
        int actualAge = 25;
        int expectedAge = 25;
        softAssert.assertNotEquals(actualAge, expectedAge, "Ages should not be equal");

        // 3. assertTrue
        boolean isLoggedIn = true;
        softAssert.assertTrue(isLoggedIn, "User should be logged in");

        // 4. assertFalse
        boolean hasError = false;
        softAssert.assertFalse(hasError, "Error flag should be false");

        // 5. assertNull
        String middleName = "Smith";
        softAssert.assertNull(middleName, "Middle name should be null");

        // 6. assertNotNull
        String firstName = null;
        softAssert.assertNotNull(firstName, "First name should not be null");

        // 7. assertSame
        String s1 = "TestNG";
        String s2 = new String("TestNG"); // different object
        softAssert.assertSame(s1, s2, "References should be same");

        // 8. assertNotSame
        String s3 = "SoftAssert";
        String s4 = s3;
        softAssert.assertNotSame(s3, s4, "References should not be same");

        // Report all assertion results
        // This must be called at the end to report all failures
        softAssert.assertAll();
    }
}
