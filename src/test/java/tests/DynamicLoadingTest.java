package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.DynamicLoadingPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DynamicLoadingTest extends BaseTest {

    @Test
    @DisplayName("Example 1: hidden element should become visible after loading finishes")
    public void hiddenElementBecomesVisibleAfterLoading() {
        DynamicLoadingPage page = new DynamicLoadingPage(driver).open(1);
        page.clickStart();

        String finishText = page.waitForFinishText();

        assertEquals("Hello World!", finishText);
    }

    @Test
    @DisplayName("Example 2: element rendered into the DOM only after loading finishes")
    public void elementIsRenderedAfterLoading() {
        DynamicLoadingPage page = new DynamicLoadingPage(driver).open(2);
        page.clickStart();

        String finishText = page.waitForFinishText();

        assertEquals("Hello World!", finishText);
    }
}
