package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;
import utils.WebDriverFactory;

/**
 * Automates TC-001: User Registration with valid data.
 */
public class RegistrationTest {

    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    private RegisterPage registerPage;

    private String testEmail;
    private static final String TEST_PASSWORD = "TestPassword123!";

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "TC-001: Verify user can successfully register a new account")
    public void testSuccessfulRegistration() {
        // Generate unique email to avoid conflicts
        testEmail = registerPage.generateUniqueEmail();

        // Navigate to registration via login page
        homePage.clickSignIn();
        loginPage.clickRegisterLink();

        // Fill registration form
        registerPage.fillRegistrationForm(
                "Shahrukh",
                "Ali",
                testEmail,
                TEST_PASSWORD
        );
        registerPage.clickRegister();

        // Verify success: redirect to login page with success message
        Assert.assertTrue(loginPage.isErrorMessageDisplayed() == false || driver.getCurrentUrl().contains("/login"),
                "User should be redirected to login page after successful registration.");

        // Alternatively, verify the URL changed to login
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/auth/login") || currentUrl.contains("/login"),
                "Registration should redirect to login page. Current URL: " + currentUrl);
    }
}
