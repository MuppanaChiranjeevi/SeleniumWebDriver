package videos47.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceDemoLoginPage {
	private WebDriver driver;

    // 1. Locators (using By class directly or @FindBy with PageFactory)
    private By usernameField = By.id("user-name");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//input[@id='login-button']");
    private By errorMessage = By.cssSelector("h3[data-test='error']");

    // Constructor to initialize WebDriver
    public SauceDemoLoginPage(WebDriver driver) {
        this.driver = driver;
        
        // Optional: Initialize elements using PageFactory for more concise locator definitions
        // PageFactory.initElements(driver, this);
    }

    // 2. Methods (actions/behaviors on the page)

    public void navigateToLoginPage() {
    		driver.get("https://www.saucedemo.com");
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton() { // Returns the next page object after a successful action
        driver.findElement(loginButton).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    public boolean isLoginPageDisplayed() {
        return driver.findElement(loginButton).isDisplayed();
    }
}
