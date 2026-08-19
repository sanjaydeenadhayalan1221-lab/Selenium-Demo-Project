package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for https://the-internet.herokuapp.com/login
 * Encapsulates all locators and actions for the login page so tests
 * never talk to Selenium's WebDriver directly.
 */
public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String URL = "https://the-internet.herokuapp.com/login";

    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");
    private final By logoutButton = By.cssSelector("a.button.secondary");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public LoginPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        return this;
    }

    public LoginPage enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
        return this;
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public LoginPage loginAs(String username, String password) {
        open();
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    public String getFlashMessage() {
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(flashMessage));
        return message.getText();
    }

    public boolean isLogoutButtonDisplayed() {
        return driver.findElements(logoutButton).size() > 0;
    }
}
