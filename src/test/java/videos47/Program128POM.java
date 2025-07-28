package videos47;

public class Program128POM {
	/*
	 * ✅ The Page Object Model (POM) is a design pattern used in Selenium to build an object-oriented, 
	 * maintainable, and reusable test automation framework for web applications.
	 * 
	 * 🔍 What is Page Object Model?
	 * In POM, every web page in the application is represented by a separate Java class, 
	 * and the elements on the page are defined as variables in that class. 
	 * Any interactions (like clicks, typing, selections) are defined as methods in that class.
	 * Example: A login page would have a LoginPage class with elements like username field, password field, 
	 * and login button, along with methods like login(username, password).
	 * 
	 * 🧱 Structure of POM
	 * 1.Page Classes
	 * 		Each page of the application has its own Java class.
	 * 		Web elements are defined using Selenium’s @FindBy annotation or By (driver.findElement())..
	 * 		Methods to perform actions on those elements.
	 * 2.Test Classes
	 * 		Use objects of the page classes.
	 * 		Contain actual test logic and assertions.
	 * 
	 * ✅ Page Factory (Optional, but commonly used with POM):
	 * PageFactory class is used to initialize web elements in the page class.
	 * The @FindBy annotation simplifies locating elements by ID, name, XPath, etc.
	 * Instead of By.id("element"), you use @FindBy annotations.
	 * Selenium's PageFactory is an enhancement to POM that simplifies element initialization. 
	 * PageFactory.initElements(driver, this) binds the @FindBy elements to the WebDriver instance.
	 * 
	 */
	/*
	 * 📁 Maven Project Structure (POM-Based Selenium Framework)
project-root/
│
├── pom.xml                          # Maven configuration file
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── yourcompany/
│                   └── pages/      # Page Object classes (e.g., LoginPage.java, HomePage.java)
│                   └── utils/      # Utility classes (e.g., DriverFactory.java, ConfigReader.java)
│
├── src/
│   └── test/
│       └── java/
│           └── com/
│               └── yourcompany/
│                   └── tests/      # Test classes (e.g., LoginTest.java)
│                   └── base/       # Base test setup class (e.g., BaseTest.java)
│
├── src/
│   └── test/
│       └── resources/
│           └── config.properties   # Configuration file (URL, credentials, browser, etc.)
│           └── testng.xml          # TestNG suite configuration file (optional)
│
└── test-output/                    # TestNG default reports (auto-generated)

	 */

}
