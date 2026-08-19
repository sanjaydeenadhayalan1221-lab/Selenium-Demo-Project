package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.SecureAreaPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for the login flow on https://the-internet.herokuapp.com/login
 * This is a public demo site maintained specifically for practicing automation.
 */
public class LoginTest extends BaseTest {

    private static final String VALID_USERNAME = "tomsmith";
    private static final String VALID_PASSWORD = "SuperSecretPassword!";

    @Test
    @DisplayName("Valid credentials should log the user in successfully")
    public void validLoginShowsSuccessMessage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(VALID_USERNAME, VALID_PASSWORD);

        String message = loginPage.getFlashMessage();

        assertTrue(message.contains("You logged into a secure area"),
                "Expected a success message but got: " + message);
        assertTrue(loginPage.isLogoutButtonDisplayed(),
                "Logout button should be visible after a successful login");
    }

    @Test
    @DisplayName("Invalid username should show an error message")
    public void invalidUsernameShowsErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("wrongUser", VALID_PASSWORD);

        String message = loginPage.getFlashMessage();

        assertTrue(message.contains("Your username is invalid"),
                "Expected an invalid username message but got: " + message);
    }

    @Test
    @DisplayName("Invalid password should show an error message")
    public void invalidPasswordShowsErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(VALID_USERNAME, "wrongPassword");

        String message = loginPage.getFlashMessage();

        assertTrue(message.contains("Your password is invalid"),
                "Expected an invalid password message but got: " + message);
    }

    @Test
    @DisplayName("Empty credentials should show an error message")
    public void emptyCredentialsShowErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("", "");

        String message = loginPage.getFlashMessage();

        assertTrue(message.contains("Your username is invalid"),
                "Expected an invalid username message but got: " + message);
    }

    @Test
    @DisplayName("A logged-in user should be able to log out successfully")
    public void logoutReturnsUserToLoginPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(VALID_USERNAME, VALID_PASSWORD);

        SecureAreaPage secureAreaPage = new SecureAreaPage(driver);
        secureAreaPage.logout();

        String message = secureAreaPage.getFlashMessage();

        assertTrue(message.contains("You logged out of the secure area"),
                "Expected a logout confirmation message but got: " + message);
    }
}
