package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.AddRemoveElementsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AddRemoveElementsTest extends BaseTest {

    @Test
    @DisplayName("Clicking 'Add Element' once should add one delete button")
    public void addingOneElementCreatesOneDeleteButton() {
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver).open();
        page.clickAdd();

        assertEquals(1, page.getDeleteButtonCount());
    }

    @Test
    @DisplayName("Clicking 'Add Element' multiple times should add that many delete buttons")
    public void addingMultipleElementsCreatesMatchingButtonCount() {
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver).open();
        page.clickAdd(5);

        assertEquals(5, page.getDeleteButtonCount());
    }

    @Test
    @DisplayName("Clicking 'Delete' should remove one element")
    public void deletingElementReducesButtonCount() {
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver).open();
        page.clickAdd(3);
        page.deleteFirst();

        assertEquals(2, page.getDeleteButtonCount());
    }
}
