package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for the two dynamic loading examples:
 * - Example 1 (https://the-internet.herokuapp.com/dynamic_loading/1):
 *   the target element exists in the DOM immediately but is hidden until loading finishes.
 * - Example 2 (https://the-internet.herokuapp.com/dynamic_loading/2):
 *   the target element is not rendered into the DOM at all until loading finishes.
 * Both cases require an explicit wait rather than a fixed sleep.
 */
public class DynamicLoadingPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By startButton = By.cssSelector("#start button");
    private final By finishText = By.id("finish");

    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public DynamicLoadingPage open(int exampleNumber) {
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/" + exampleNumber);
        wait.until(ExpectedConditions.elementToBeClickable(startButton));
        return this;
    }

    public DynamicLoadingPage clickStart() {
        driver.findElement(startButton).click();
        return this;
    }

    public String waitForFinishText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(finishText)).getText();
    }
}
