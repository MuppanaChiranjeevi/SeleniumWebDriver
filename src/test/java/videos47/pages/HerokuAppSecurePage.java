package videos47.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HerokuAppSecurePage {
    private WebDriver driver;

    // Constructor
    public HerokuAppSecurePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // Initialize @FindBy elements
    }

    // WebElements
    @FindBy(id = "flash")
    private WebElement flashMessage;

    @FindBy(css = "h2")
    private WebElement header;

    @FindBy(xpath= "//a[@href='/logout']")
    private WebElement logoutButton;

    // Actions
    public String getFlashMessage() {
        return flashMessage.getText();
    }

    public String getHeaderText() {
        return header.getText();
    }

    public boolean isLogoutButtonDisplayed() {
        return logoutButton.isDisplayed();
    }
}
