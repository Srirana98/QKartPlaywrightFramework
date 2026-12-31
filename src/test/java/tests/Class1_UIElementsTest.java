package tests;

import base.BaseTest;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;
import pages.HomePage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Class1_UIElementsTest extends BaseTest {

    @Test
    public void verifyAllElementsPresentAndClickable() {

        HomePage home = new HomePage(page());

        // Verify homepage UI elements
        home.verifyGuestControls();

        System.out.println("Homepage UI validation passed");

        // Verify Login button navigation
        home.openLogin();

        assertThat(page().locator("#username")).isVisible();
        assertThat(page().locator("#password")).isVisible();

        System.out.println("Login page validation passed");

        // Return to homepage
        page().getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Back to explore")).click();

        assertThat(home.searchBox()).isVisible();

        System.out.println("Returned to homepage");

        // Verify Register button navigation
        home.openRegister();

        assertThat(page().locator("#username")).isVisible();
        assertThat(page().locator("#password")).isVisible();
        assertThat(page().locator("#confirmPassword")).isVisible();

        System.out.println("Register page validation passed");

        System.out.println("Class 1 completed successfully");
    }
}