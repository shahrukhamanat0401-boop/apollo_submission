package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for the Home / Landing page.
 */
public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By signInLink = By.cssSelector("[data-test='nav-sign-in']");
    private final By searchInput = By.cssSelector("[data-test='search-query']");
    private final By searchButton = By.cssSelector("[data-test='search-submit']");
    private final By categoryHandTools = By.cssSelector("[data-test='nav-categories']");
    private final By productCard = By.cssSelector("[data-test='product-card']");
    private final By cartBadge = By.cssSelector("[data-test='cart-quantity']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickSignIn() {
        wait.until(ExpectedConditions.elementToBeClickable(signInLink)).click();
    }

    public void searchFor(String query) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(query);
        driver.findElement(searchButton).click();
    }

    public void selectFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(productCard)).click();
    }

    public String getCartBadgeCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText().trim();
    }

    public boolean isProductCardVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productCard)).isDisplayed();
    }
}
