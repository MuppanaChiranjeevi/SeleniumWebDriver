package videos47.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeHRMLoginPage {
    WebDriver driver;

    // Constructor
    public OrangeHRMLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Web elements
    @FindBy(name = "username")
    WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(css = "button[type='submit']")
    WebElement loginButton;
    
    @FindBy(xpath = "//div[@role='alert']")
    WebElement error;

    // Actions
    public void navigateToLoginPage(String url) {
        driver.get(url);
    }
    public void enterUsername(String user) {
        username.sendKeys(user);
    }

    public void enterPassword(String pass) {
        password.sendKeys(pass);
    }

    public void clickLoginButton() {
        loginButton.click();
    }
    public boolean errorDisplay() {
      	return error.isDisplayed();
    }

    public void login(String user, String pass) {
    	enterUsername(user);
    	enterPassword(pass);
    	clickLoginButton();
    }
}

