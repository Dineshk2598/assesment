package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    private final String BASE_URL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));

        driver.get(BASE_URL);

        loginPage = new LoginPage(driver);

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(webDriver ->
                        webDriver.getTitle().contains("OrangeHRM"));
    }

    // TC01 - Positive Login
    @Test
    public void validLoginTest() {

        loginPage.login("Admin", "admin123");

        String dashboardText = loginPage.getDashboardText();

        Assert.assertEquals(
                dashboardText,
                "Dashboard",
                "Dashboard should be displayed after successful login"
        );
    }

    // TC02 - Negative Login
    @Test
    public void invalidLoginTest() {

        loginPage.login("Admin", "wrongPassword");

        String errorMessage =
                loginPage.getInvalidCredentialsMessage();

        Assert.assertEquals(
                errorMessage,
                "Invalid credentials",
                "Invalid credentials message should be displayed"
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}