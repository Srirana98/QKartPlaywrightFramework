package tests;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import utilities.ConfigReader;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Class4_LoginTest extends BaseTest {
    @Test
    public void verifyLoginAndLogoutLink() {
        LoginPage login = new HomePage(page()).openLogin();
        login.fillAndSubmit(ConfigReader.get("demoUsername"),
                ConfigReader.get("demoPassword"));

        // Playwright has no implicit wait. Locators auto-wait; this assertion retries.
        assertThat(new HomePage(page()).logoutButton()).isVisible(
                new com.microsoft.playwright.assertions.LocatorAssertions.IsVisibleOptions()
                        .setTimeout(10000));

        System.out.println("Login verified; Logout is displayed");
    }
}
