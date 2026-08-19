package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for https://the-internet.herokuapp.com/hovers
 * Three user "figures"; hovering over one reveals a caption with a name
 * and a "View profile" link.
 */
public class HoversPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final Actions actions;
    private static final String URL = "https://the-internet.herokuapp.com/hovers";

    private final By figures = By.className("figure");
    private final By caption = By.className("figcaption");

    public HoversPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    public HoversPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(figures));
        return this;
    }

    public int getFigureCount() {
        return driver.findElements(figures).size();
    }

    public HoversPage hoverOverFigure(int index) {
        List<WebElement> allFigures = driver.findElements(figures);
        actions.moveToElement(allFigures.get(index)).perform();
        return this;
    }

    public boolean isCaptionVisibleFor(int index) {
        List<WebElement> allFigures = driver.findElements(figures);
        WebElement figureCaption = allFigures.get(index).findElement(caption);
        return figureCaption.isDisplayed();
    }

    public String getCaptionTextFor(int index) {
        List<WebElement> allFigures = driver.findElements(figures);
        return allFigures.get(index).findElement(caption).getText();
    }
}
