package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for https://the-internet.herokuapp.com/checkboxes
 * The page has two checkboxes: #1 starts unchecked, #2 starts checked.
 */
public class CheckboxesPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String URL = "https://the-internet.herokuapp.com/checkboxes";

    private final By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public CheckboxesPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkboxes));
        return this;
    }

    private List<WebElement> getCheckboxes() {
        return driver.findElements(checkboxes);
    }

    public boolean isChecked(int index) {
        return getCheckboxes().get(index).isSelected();
    }

    public CheckboxesPage toggle(int index) {
        getCheckboxes().get(index).click();
        return this;
    }
}
