package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for https://the-internet.herokuapp.com/javascript_alerts
 * Covers native JS alert, confirm, and prompt dialogs.
 */
public class JavaScriptAlertsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String URL = "https://the-internet.herokuapp.com/javascript_alerts";

    private final By jsAlertButton = By.xpath("//button[text()='Click for JS Alert']");
    private final By jsConfirmButton = By.xpath("//button[text()='Click for JS Confirm']");
    private final By jsPromptButton = By.xpath("//button[text()='Click for JS Prompt']");
    private final By result = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public JavaScriptAlertsPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(jsAlertButton));
        return this;
    }

    public String triggerAlertAndAccept() {
        driver.findElement(jsAlertButton).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        return getResultText();
    }

    public String triggerConfirmAndDismiss() {
        driver.findElement(jsConfirmButton).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
        return getResultText();
    }

    public String triggerPromptAndAcceptWithText(String text) {
        driver.findElement(jsPromptButton).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
        return getResultText();
    }

    private String getResultText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(result)).getText();
    }
}
