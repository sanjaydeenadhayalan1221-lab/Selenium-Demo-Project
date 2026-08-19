package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for https://the-internet.herokuapp.com/dropdown
 * A standard HTML <select> with a default disabled option plus Option 1 / Option 2.
 */
public class DropdownPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String URL = "https://the-internet.herokuapp.com/dropdown";

    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public DropdownPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdown));
        return this;
    }

    private Select getSelect() {
        return new Select(driver.findElement(dropdown));
    }

    public String getSelectedOptionText() {
        return getSelect().getFirstSelectedOption().getText();
    }

    public DropdownPage selectByVisibleText(String text) {
        getSelect().selectByVisibleText(text);
        return this;
    }

    public DropdownPage selectByValue(String value) {
        getSelect().selectByValue(value);
        return this;
    }
}
