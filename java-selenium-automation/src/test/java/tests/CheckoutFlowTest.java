package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;
import utils.WebDriverFactory;

/**
 * Automates an end-to-end checkout flow:
 * Login -> Search -> Select Product -> Add to Cart -> Proceed to Checkout -> Confirm Order.
 */
public class CheckoutFlowTest {

    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;

    private static final String TEST_EMAIL = "customer@practicesoftwaretesting.com";
    private static final String TEST_PASSWORD = "welcome01";

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        cartPage = new CartPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "TC-005: Verify user can complete a checkout flow end-to-end")
    public void testEndToEndCheckout() {
        // Step 1: Login
        homePage.clickSignIn();
        loginPage.login(TEST_EMAIL, TEST_PASSWORD);
        Assert.assertTrue(loginPage.isDashboardVisible(), "Login should be successful before checkout.");

        // Step 2: Search for a product
        homePage.searchFor("Pliers");
        Assert.assertTrue(homePage.isProductCardVisible(), "Search results should contain at least one product.");

        // Step 3: Select first product
        homePage.selectFirstProduct();
        Assert.assertTrue(productPage.isProductTitleVisible(), "Product detail page should be displayed.");

        // Step 4: Add to cart
        productPage.addToCart();
        Assert.assertEquals(homePage.getCartBadgeCount(), "1", "Cart should contain 1 item after adding.");

        // Step 5: Proceed to checkout (navigate to cart first)
        driver.navigate().to("https://practicesoftwaretesting.com/cart");
        Assert.assertTrue(cartPage.isCartItemPresent(), "Cart page should display the added item.");

        cartPage.proceedToCheckout();
        cartPage.selectPaymentMethod();
        cartPage.proceedToPayment();
        cartPage.confirmOrder();

        // Step 6: Assert order confirmation
        Assert.assertTrue(cartPage.isOrderConfirmationDisplayed(),
                "Order confirmation message should be displayed after successful checkout.");
    }
}
