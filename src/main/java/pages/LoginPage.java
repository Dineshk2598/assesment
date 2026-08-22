package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By dashboardText = By.xpath("//h6[text()='Dashboard']");
    private By invalidCredentialsMessage =
            By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        WebElement usernameElement =
                wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));

        usernameElement.clear();
        usernameElement.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passwordElement =
                wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));

        passwordElement.clear();
        passwordElement.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton))
                .click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getDashboardText() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(dashboardText)
        ).getText();
    }

    public String getInvalidCredentialsMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(invalidCredentialsMessage)
        ).getText();
    }
}