package videos43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Program107 {
	/*
	 * In TestNG, assertions are used to validate whether a test case has passed or failed. 
	 * If an assertion fails, TestNG marks the test as failed.
	 * TestNG assertions are used to verify that the expected results match the actual results in automated tests.
	 * They are provided by the org.testng.Assert class in TestNG.
	 * TestNG provides two types of assertions:
	 * 1. Hard Assertions (org.testng.Assert)
	 * 		   Hard assertions immediately fail the test and stop further execution in that test method when the assertion fails.
	 * 2. Soft Assertions (org.testng.asserts.SoftAssert)
	 * 		   Soft assertions allow the test to continue executing even if some assertions fail. At the end, you must call assertAll() to collect and throw the failures.
	 * 
	 * import org.testng.Assert;
			Assert.assertEquals(actual, expected);             // Check equality
			Assert.assertNotEquals(actual, expected);          // Check inequality
			Assert.assertTrue(condition);                      // Check if condition is true
			Assert.assertFalse(condition);                     // Check if condition is false
			Assert.assertNull(object);                         // Check if object is null
			Assert.assertNotNull(object);                      // Check if object is not null
			Assert.fail("Forcefully fail the test");           // Manually fail the test
			Assert.assertSame(actual, expected)				  // Check if two objects refer to the same object.
			Assert.assertNotSame(actual, expected)			  // Check if two objects do not refer to the same object.

	 */
	@Test
    public void testHardAssertions() {
        String actualValue = "TestNG";
        String expectedValue = "TestNG";
        
        // uncomment one by one
        Assert.assertEquals(actualValue, expectedValue, "Strings do not match!");
        // Assert.assertNotEquals(actualValue, expectedValue, "Values should not be equal!");
        // Assert.assertTrue(actualValue.contains("Test"), "String does not contain 'Test'!");
        
        //Assert.assertTrue(5 > 3, "Condition is not true!");
        //Assert.assertFalse(5 > 3, "Condition is not false!");
        
        Object object1 = null;
		//Assert.assertNull(object1, "Object is not null!");
		//Assert.assertNotNull(object1, "Object is null!");
		
		Object object2 = null;
		Assert.assertSame(object1, object2, "Objects are not the same!");
		//Assert.assertNotSame(object1, object2, "Objects are the same!");
		
		//Assert.fail("Test failed intentionally!");
    }

}
