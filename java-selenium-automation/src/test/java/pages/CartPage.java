package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for the Cart and Checkout flow.
 */
public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By proceedToCheckoutButton = By.cssSelector("[data-test='proceed-1']");
    private final By proceedToPaymentButton = By.cssSelector("[data-test='proceed-2']");
    private final By confirmOrderButton = By.cssSelector("[data-test='finish']");
    private final By orderConfirmationMessage = By.cssSelector("[data-test='order-confirmation']");
    private final By paymentMethodBankTransfer = By.cssSelector("[data-test='payment-method']");
    private final By cartItemRow = By.cssSelector("[data-test='cart-item']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void proceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)).click();
    }

    public void selectPaymentMethod() {
        wait.until(ExpectedConditions.elementToBeClickable(paymentMethodBankTransfer)).click();
    }

    public void proceedToPayment() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedToPaymentButton)).click();
    }

    public void confirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton)).click();
    }

    public boolean isOrderConfirmationDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmationMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCartItemPresent() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cartItemRow)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
