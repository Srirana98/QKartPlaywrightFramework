package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public final class LoginPage extends BasePage {

    public LoginPage(Page page) {
        super(page);
    }

    public void fillAndSubmit(String username, String password) {

        System.out.println("Entering username");

        page.locator("#username").fill(username);

        System.out.println("Entering password");

        page.locator("#password").fill(password);

        System.out.println("Clicking Login submit button");

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Login to QKart")).click();

        System.out.println("Login button clicked");
    }

    public HomePage login(String username, String password) {

        fillAndSubmit(username, password);

        HomePage home = new HomePage(page);

        home.verifyAuthenticated();

        System.out.println("Login successful");

        return home;
    }
}