package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object for https://the-internet.herokuapp.com/add_remove_elements/
 * Clicking "Add Element" dynamically adds a "Delete" button; clicking
 * a "Delete" button removes that element from the DOM.
 */
public class AddRemoveElementsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final String URL = "https://the-internet.herokuapp.com/add_remove_elements/";

    private final By addButton = By.xpath("//button[text()='Add Element']");
    private final By deleteButtons = By.cssSelector("button.added-manually");

    public AddRemoveElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public AddRemoveElementsPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(addButton));
        return this;
    }

    public AddRemoveElementsPage clickAdd() {
        driver.findElement(addButton).click();
        return this;
    }

    public AddRemoveElementsPage clickAdd(int times) {
        for (int i = 0; i < times; i++) {
            clickAdd();
        }
        return this;
    }

    public List<org.openqa.selenium.WebElement> getDeleteButtons() {
        return driver.findElements(deleteButtons);
    }

    public int getDeleteButtonCount() {
        return getDeleteButtons().size();
    }

    public AddRemoveElementsPage deleteFirst() {
        getDeleteButtons().get(0).click();
        return this;
    }
}
