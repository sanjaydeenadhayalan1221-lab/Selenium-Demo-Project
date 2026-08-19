package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HoversPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HoversTest extends BaseTest {

    @Test
    @DisplayName("There should be exactly three hoverable figures on the page")
    public void pageHasThreeFigures() {
        HoversPage page = new HoversPage(driver).open();

        assertEquals(3, page.getFigureCount());
    }

    @Test
    @DisplayName("Hovering over a figure should reveal its caption")
    public void hoveringRevealsCaption() {
        HoversPage page = new HoversPage(driver).open();
        page.hoverOverFigure(0);

        assertTrue(page.isCaptionVisibleFor(0), "Caption should become visible on hover");
        assertTrue(page.getCaptionTextFor(0).contains("View profile"),
                "Caption should contain a 'View profile' link");
    }
}
