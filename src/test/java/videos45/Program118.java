package videos45;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Program118 {
	/*
	 * Parameterization in TestNG allows you to run the same test method multiple times with different sets of data.
	 * This is extremely useful in data-driven testing, where you want to validate the behavior of a feature with various input combinations.
	 * Types of Parameterization in TestNG
	 * 1. Using @Parameters Annotation (from testng.xml)  --> Parallel Testing --> (Only for Single Set)
	 * 		Parameters are defined in the testng.xml file.
	 * 		The test method accesses these parameters using the @Parameters annotation.
	 * 		Parameters are passed as arguments to the test method	 
	 * 2. Using @DataProvider Annotation  --> Useful for parallel testing & DDT --> For Multiple Sets 
	 * 		A separate method annotated with @DataProvider supplies test data
	 * 		The test method is annotated with @Test(dataProvider = "name")
	 * 		The data provider method returns an array of objects
	 * 
	 * In TestNG, a @DataProvider name must be unique within the same class to avoid conflicts. 
	 * If you're generating multiple data providers, each should have a unique identifier.
	 * 
	 */
	   
	 @Test
	 @Parameters({"username", "password"})
	 public void loginTest(String username, String password) {
	        System.out.println("Username: " + username);
	        System.out.println("Password: " + password);
	        System.out.println("Logging in with username: " + username + " and password: " + password);

	}

}
