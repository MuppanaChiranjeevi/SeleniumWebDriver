package videos47.tests;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import videos47.pages.WebShopCartPage;
import videos47.pages.WebShopLoginPage;
import videos47.pages.WebShopProductPage;


public class WebShopLoginTest {

    WebDriver driver;
    WebShopLoginPage loginPage;
    WebShopProductPage productPage;
    WebShopCartPage cartPage;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/login");
        driver.manage().window().maximize();
    }

    @Test(priority = 2)
    public void testLoginAndAddProductToCart() throws InterruptedException {
        loginPage = new WebShopLoginPage(driver);
        productPage = new WebShopProductPage(driver);
        cartPage = new WebShopCartPage(driver);

        loginPage.login("romanreigns@example.com", "test@123");
        Thread.sleep(2000);
        Assert.assertEquals(productPage.getAccountName(),"romanreigns@example.com", "Login Failed!");

        productPage.addProductToCart();
        Thread.sleep(2000);
        Assert.assertEquals(productPage.getCartQuantity().replace("(", "").replace(")", ""), "1", "Product not added to cart!");
    }

    @Test(priority = 1)
    public void testInvalidLoginShowsError() {
        loginPage = new WebShopLoginPage(driver);
        loginPage.login("wrong@example.com", "wrongpassword");

        Assert.assertTrue(loginPage.getErrorMessage().contains("Login was unsuccessful"), "Error message not displayed.");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
    @Test(priority = 3)
    public void testLoginAndRemoveProductFromCart() throws InterruptedException {
        loginPage = new WebShopLoginPage(driver);
        productPage = new WebShopProductPage(driver);
        cartPage = new WebShopCartPage(driver);

        loginPage.login("romanreigns@example.com", "test@123");
        Thread.sleep(2000);
        Assert.assertEquals(productPage.getAccountName(),"romanreigns@example.com", "Login Failed!");

        cartPage.goToCart();
        Thread.sleep(2000);
        cartPage.removeFromCart();
        cartPage.updateCart();
        Thread.sleep(2000);
        Assert.assertTrue(cartPage.orderStatus().contains("Your Shopping Cart is empty!"),"Card updated unsuccessful");
    }
}
