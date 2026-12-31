package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import java.util.regex.Pattern;

public abstract class BasePage {

    protected final Page page;

    protected BasePage(Page page) {
        this.page = page;
    }

    protected Locator button(String label) {

        return page.locator("button:visible, a:visible")
                .filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile(
                        "^\\s*" + Pattern.quote(label) + "\\s*$",
                        Pattern.CASE_INSENSITIVE)))
                .first();
    }

    protected void waitVisible(Locator locator) {

        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
    }

    protected void click(Locator locator) {

        locator.click();
    }

    protected void type(Locator locator, String value) {

        locator.fill(value);
    }
}