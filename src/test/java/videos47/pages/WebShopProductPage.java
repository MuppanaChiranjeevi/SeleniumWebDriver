package videos47.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WebShopProductPage {
    WebDriver driver;

    @FindBy(xpath = "(//a[@class='account'])[1]")
    WebElement Account;
    @FindBy(xpath = "(//input[@value='Add to cart'])[2]")
    WebElement addToCartButton;

    @FindBy(css = ".cart-qty")
    WebElement cartQuantity;
    

    public WebShopProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addProductToCart() {
        addToCartButton.click();
    }

    public String getCartQuantity() {
        return cartQuantity.getText();
    }
    public String getAccountName() {
        return Account.getText();
    }
}
