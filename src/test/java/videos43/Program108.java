package videos43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Program108 {

    @Test
    public void testAllAssertions() {

        // 1. assertEquals
        String actualTitle = "Dashboard";
        String expectedTitle = "Dashboard";
        Assert.assertEquals(actualTitle, expectedTitle, "Titles should match");

        // 2. assertNotEquals
        int actualAge = 25;
        int wrongAge = 30;
        Assert.assertNotEquals(actualAge, wrongAge, "Ages should not match");

        // 3. assertTrue
        boolean isLoggedIn = true;
        Assert.assertTrue(isLoggedIn, "User should be logged in");

        // 4. assertFalse
        boolean hasError = false;
        Assert.assertFalse(hasError, "Error flag should be false");

        // 5. assertNull
        String middleName = null;
        Assert.assertNull(middleName, "Middle name should be null");

        // 6. assertNotNull
        String firstName = "John";
        Assert.assertNotNull(firstName, "First name should not be null");

        // 7. assertSame
        String s1 = "TestNG";
        String s2 = s1; // same reference
        Assert.assertSame(s1, s2, "Both references should point to the same object");

        // 8. assertNotSame
        String s3 = new String("TestNG");
        String s4 = new String("TestNG"); // different objects with same content
        Assert.assertNotSame(s3, s4, "Different object references expected");

        // 9. fail (uncomment to test a forced failure)
        // Assert.fail("Forcefully failing the test");
    }
}
