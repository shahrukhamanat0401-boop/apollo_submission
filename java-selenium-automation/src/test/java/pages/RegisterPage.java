package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.UUID;

/**
 * Page Object for the Registration page.
 */
public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By firstNameInput = By.cssSelector("[data-test='first-name']");
    private final By lastNameInput = By.cssSelector("[data-test='last-name']");
    private final By dateOfBirthInput = By.cssSelector("[data-test='dob']");
    private final By addressInput = By.cssSelector("[data-test='address']");
    private final By postcodeInput = By.cssSelector("[data-test='postcode']");
    private final By cityInput = By.cssSelector("[data-test='city']");
    private final By stateInput = By.cssSelector("[data-test='state']");
    private final By countrySelect = By.cssSelector("[data-test='country']");
    private final By phoneInput = By.cssSelector("[data-test='phone']");
    private final By emailInput = By.cssSelector("[data-test='email']");
    private final By passwordInput = By.cssSelector("[data-test='password']");
    private final By registerButton = By.cssSelector("[data-test='register-submit']");
    private final By successMessage = By.cssSelector("[data-test='register-success']");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillRegistrationForm(String firstName, String lastName, String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(dateOfBirthInput).sendKeys("1990-01-01");
        driver.findElement(addressInput).sendKeys("123 Test Street");
        driver.findElement(postcodeInput).sendKeys("12345");
        driver.findElement(cityInput).sendKeys("Test City");
        driver.findElement(stateInput).sendKeys("Test State");
        // Select country from dropdown (simplified for US)
        driver.findElement(countrySelect).sendKeys("US");
        driver.findElement(phoneInput).sendKeys("1234567890");
        driver.findElement(emailInput).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickRegister() {
        driver.findElement(registerButton).click();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String generateUniqueEmail() {
        return "test.user." + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }
}
