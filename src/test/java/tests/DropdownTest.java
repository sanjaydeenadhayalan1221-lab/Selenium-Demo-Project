package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.DropdownPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DropdownTest extends BaseTest {

    @Test
    @DisplayName("Dropdown should show the placeholder option by default")
    public void dropdownHasDefaultPlaceholder() {
        DropdownPage page = new DropdownPage(driver).open();

        assertEquals("Please select an option", page.getSelectedOptionText());
    }

    @Test
    @DisplayName("Selecting 'Option 1' by visible text should update the selection")
    public void selectOptionOneByVisibleText() {
        DropdownPage page = new DropdownPage(driver).open();
        page.selectByVisibleText("Option 1");

        assertEquals("Option 1", page.getSelectedOptionText());
    }

    @Test
    @DisplayName("Selecting option by value '2' should update the selection to 'Option 2'")
    public void selectOptionTwoByValue() {
        DropdownPage page = new DropdownPage(driver).open();
        page.selectByValue("2");

        assertEquals("Option 2", page.getSelectedOptionText());
    }
}
