package videos47.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WebShopCartPage {
    WebDriver driver;

    @FindBy(xpath ="(//a[@href='/cart'])[1]")
    WebElement shoppingCart;
    @FindBy(css = ".remove-from-cart")
    WebElement removeFromCartButton;

    @FindBy(name = "updatecart")
    WebElement updateCartButton;
    
    @FindBy(id = "checkout")
    WebElement checkoutButton;
    
    @FindBy(css = "[class='order-summary-content']")
    WebElement OrderSummary;

    public WebShopCartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public void goToCart() {
    		shoppingCart.click();
    }
    public void removeFromCart() {
        removeFromCartButton.click();
    }
    public void updateCart() {
    		updateCartButton.click();
    }

    public void proceedToCheckout() {
        checkoutButton.click();
    }
    public String orderStatus() {
    		return OrderSummary.getText();
    }
}
