package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.WebDriverFactory;

/**
 * Automates TC-002: User Login with valid credentials.
 * Precondition: a registered account exists.
 */
public class LoginTest {

    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;

    // Use a known pre-registered test account for demo purposes.
    // In a real environment, this would be created via API or seeded database.
    private static final String TEST_EMAIL = "customer@practicesoftwaretesting.com";
    private static final String TEST_PASSWORD = "welcome01";

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test(description = "TC-002: Verify user can log in with valid credentials")
    public void testSuccessfulLogin() {
        // Navigate to login page
        homePage.clickSignIn();

        // Enter credentials and submit
        loginPage.login(TEST_EMAIL, TEST_PASSWORD);

        // Assert dashboard is visible after login
        Assert.assertTrue(loginPage.isDashboardVisible(),
                "User dashboard should be visible after successful login.");
    }

    @Test(description = "TC-002b: Verify login fails with invalid password")
    public void testLoginWithInvalidPassword() {
        homePage.clickSignIn();
        loginPage.login(TEST_EMAIL, "wrongpassword");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "An error message should be displayed for invalid credentials.");
    }
}
