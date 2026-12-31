package pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class CheckoutPage extends BasePage {

    public CheckoutPage(Page page) {
        super(page);
    }

    private Locator address(String value) {

        return page.locator(".address-item")
                .filter(new Locator.FilterOptions()
                .setHas(page.getByText(value,
                        new Page.GetByTextOptions()
                                .setExact(true))));
    }

    public void addAddress(String value) {

        System.out.println("Clicking Add New Address");

        page.locator("#add-new-btn").click();

        System.out.println("Entering address: " + value);

        page.getByPlaceholder("Enter your complete address")
                .fill(value);

        System.out.println("Clicking Add button");

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Add")
                        .setExact(true)).click();

        System.out.println("Add button clicked");

        verifyAddress(value);
    }

    public void verifyAddress(String value) {

        assertThat(address(value)).isVisible();

        System.out.println("Address verified: " + value);
    }

    public void deleteAddress(String value) {

        Locator row = address(value);

        waitVisible(row);

        row.getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions()
                        .setName("Delete")
                        .setExact(true)).click();

        assertThat(row).hasCount(0);

        System.out.println("Address deleted: " + value);
    }
}