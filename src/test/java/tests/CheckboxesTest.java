package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CheckboxesPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckboxesTest extends BaseTest {

    @Test
    @DisplayName("Checkboxes should have the correct default state")
    public void checkboxesHaveCorrectDefaultState() {
        CheckboxesPage page = new CheckboxesPage(driver).open();

        assertFalse(page.isChecked(0), "Checkbox 1 should start unchecked");
        assertTrue(page.isChecked(1), "Checkbox 2 should start checked");
    }

    @Test
    @DisplayName("Clicking a checkbox should toggle its checked state")
    public void checkboxToggleChangesState() {
        CheckboxesPage page = new CheckboxesPage(driver).open();

        boolean initialState = page.isChecked(0);
        page.toggle(0);

        assertTrue(page.isChecked(0) != initialState,
                "Checkbox state should flip after clicking it");
    }
}
