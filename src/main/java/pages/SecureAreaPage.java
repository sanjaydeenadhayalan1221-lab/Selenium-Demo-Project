package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for the "Secure Area" page shown after a successful login
 * at https://the-internet.herokuapp.com/secure
 */
public class SecureAreaPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By heading = By.tagName("h2");
    private final By logoutButton = By.cssSelector("a.button.secondary");
    private final By flashMessage = By.id("flash");

    public SecureAreaPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getHeadingText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(heading)).getText();
    }

    public void logout() {
        driver.findElement(logoutButton).click();
    }

    public String getFlashMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(flashMessage)).getText();
    }
}
