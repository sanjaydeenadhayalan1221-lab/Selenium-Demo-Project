package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.JavaScriptAlertsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JavaScriptAlertsTest extends BaseTest {

    @Test
    @DisplayName("Accepting a JS alert should show a confirmation result")
    public void acceptingAlertShowsResult() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver).open();

        String result = page.triggerAlertAndAccept();

        assertEquals("You successfully clicked an alert", result);
    }

    @Test
    @DisplayName("Dismissing a JS confirm should show a cancel result")
    public void dismissingConfirmShowsCancelResult() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver).open();

        String result = page.triggerConfirmAndDismiss();

        assertEquals("You clicked: Cancel", result);
    }

    @Test
    @DisplayName("Accepting a JS prompt with text should echo that text back")
    public void acceptingPromptEchoesEnteredText() {
        JavaScriptAlertsPage page = new JavaScriptAlertsPage(driver).open();

        String result = page.triggerPromptAndAcceptWithText("Selenium");

        assertEquals("You entered: Selenium", result);
    }
}
