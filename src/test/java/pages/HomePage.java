

package pages;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.*;
import org.testng.Assert;
import java.util.regex.Pattern;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class HomePage extends BasePage {
    public HomePage(Page page) { super(page); }

 
    public Locator loginButton() {
        return page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Login"));
    
    }

    public Locator registerButton() {
        return page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions()
                        .setName("Register"));
    }
    public Locator logoutButton() {
        return page.locator("button, a").filter(new Locator.FilterOptions()
                .setHasText(Pattern.compile("^\\s*Logout\\s*$", Pattern.CASE_INSENSITIVE))).first();
    }
    public Locator searchBox() {
        // QKart has desktop and mobile inputs. Select the currently visible one.
        return page.locator("input[name='search']:visible").first();
    }

    public void verifyGuestControls() {
        assertThat(loginButton()).isVisible();
        assertThat(loginButton()).isEnabled();
        loginButton().click(new Locator.ClickOptions().setTrial(true));
        assertThat(registerButton()).isVisible();
        assertThat(registerButton()).isEnabled();
        registerButton().click(new Locator.ClickOptions().setTrial(true));
        assertThat(searchBox()).isVisible();
        assertThat(searchBox()).isEditable();
        searchBox().click();
        assertThat(searchBox()).isFocused();
    }

 
    public LoginPage openLogin() {

        loginButton().click();

        assertThat(page.locator("#username")).isVisible();

        assertThat(page.locator("#password")).isVisible();

        System.out.println("Login page URL: " + page.url());

        return new LoginPage(page);
    }
    
    public RegisterPage openRegister() {

        registerButton().click();

        assertThat(page.locator("#username")).isVisible();

        assertThat(page.locator("#password")).isVisible();

        assertThat(page.locator("#confirmPassword")).isVisible();

        System.out.println("Register page URL: " + page.url());

        return new RegisterPage(page);
    }
    
    public String placeholder() { return searchBox().getAttribute("placeholder"); }

    public void awaitProducts() { waitVisible(page.locator(".card").first()); }

    public int imageCount() {
        awaitProducts();
        return page.locator("img").count();
    }

    public int linkCount() {
        awaitProducts();
        return page.locator("a").count();
    }

    public void search(String term) { type(searchBox(), term); }

    // Safely use the product image's accessible name within a card or cart.
    private Locator productImage(String name) {
        return page.getByRole(com.microsoft.playwright.options.AriaRole.IMG,
                new Page.GetByRoleOptions().setName(name).setExact(true));
    }

    public Locator product(String name) {
        Locator card = page.locator(".card").filter(new Locator.FilterOptions()
                .setHas(productImage(name)));
        waitVisible(card);
        return card;
    }

    public void selectSize(String name, String size) {
        Locator select = product(name).locator("select");
        select.selectOption(new com.microsoft.playwright.options.SelectOption().setLabel(size));
        Assert.assertEquals(select.locator("option:checked").innerText(), size,
                "Shoe size not selected");
    }

    public void addProduct(String name) {
        click(product(name).locator("button.card-button"));
    }

    public Locator cartProduct(String name) {
        return page.locator(".cart").getByRole(com.microsoft.playwright.options.AriaRole.IMG,
                new Locator.GetByRoleOptions().setName(name).setExact(true));
    }

    public void verifyCartItem(String name) { assertThat(cartProduct(name)).isVisible(); }

    public int cartQuantity(String name) {
        Locator image = cartProduct(name);
        waitVisible(image);
        Locator quantity = image.locator("xpath=../..").getByTestId("item-qty");
        return Integer.parseInt(quantity.innerText().trim());
    }

    public int cartImageCount(String name) { return cartProduct(name).count(); }

    public CheckoutPage checkout() {
        click(page.locator("button.checkout-btn"));
        page.waitForURL("**/checkout");
        return new CheckoutPage(page);
    }

    public void verifyAuthenticated() {
        assertThat(logoutButton()).isVisible(new com.microsoft.playwright.assertions.LocatorAssertions.IsVisibleOptions()
                .setTimeout(utilities.ConfigReader.number("timeout") * 1000.0));
    }
}
