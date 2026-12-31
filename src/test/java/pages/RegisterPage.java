package pages;

import com.microsoft.playwright.*;
import java.util.regex.Pattern;

public final class RegisterPage extends BasePage {

    public RegisterPage(Page page) {
        super(page);
    }

    public LoginPage register(String username, String password) {

        type(page.locator("#username"), username);

        type(page.locator("#password"), password);

        type(page.locator("#confirmPassword"), password);

        Locator registerNow = page.locator("button:visible, a:visible")
                .filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile(
                        "^\\s*Register Now\\s*$",
                        Pattern.CASE_INSENSITIVE)))
                .first();

        click(registerNow);

        page.waitForURL("**/login");

        return new LoginPage(page);
    }
}