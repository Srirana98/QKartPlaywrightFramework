package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.*;
import utilities.ConfigReader;

public class Class6_PurchaseFlowTest extends ShoppingSupport {

    @Test
    public void registerLoginCartAndCheckout() {

        HomePage home = registerAndLogin();

        SoftAssert soft = new SoftAssert();

        String racquet = ConfigReader.get("racquet");
        String shoes = ConfigReader.get("shoes");

        // Wait for the login notification to disappear.
        Toast.waitForPreviousMessages(page());

        // Add racquet to cart.
        System.out.println("Adding racquet to cart");

        home.addProduct(racquet);

     // Validate successful product addition using cart contents.
     home.verifyCartItem(racquet);

     Assert.assertEquals(
             home.cartQuantity(racquet),
             1,
             "Racquet should be successfully added to cart"
     );

     System.out.println("PASS: Racquet successfully added to cart");

        home.addProduct(racquet);

        assertToast(soft,
                ConfigReader.get("expectedDuplicateMessage"));

        soft.assertEquals(
                home.cartQuantity(racquet), 1,
                "Duplicate attempt must not change quantity");

        // Select shoe size and add shoes.
        System.out.println("Selecting shoe size");

        home.selectSize(
                shoes, ConfigReader.get("shoeSize"));

        home.addProduct(shoes);

        home.verifyCartItem(shoes);

        soft.assertEquals(home.cartQuantity(shoes), 1);

        // Verify product images in cart.
        soft.assertEquals(home.cartImageCount(racquet), 1);
        soft.assertEquals(home.cartImageCount(shoes), 1);

        // Navigate to checkout.
        System.out.println("Navigating to checkout");

        CheckoutPage checkout = home.checkout();

        Assert.assertTrue(page().url().contains("/checkout"));

        soft.assertEquals(
                page().title(),
                ConfigReader.get("expectedTitle"),
                "Checkout browser title");

        // Add and verify addresses.
        String a = ConfigReader.get("address1");
        String b = ConfigReader.get("address2");

        checkout.addAddress(a);
        checkout.addAddress(b);

        // Delete first address and verify second address.
        checkout.deleteAddress(a);
        checkout.verifyAddress(b);

        // Clean up the remaining test address.
        checkout.deleteAddress(b);

        // Validate all soft assertions.
        soft.assertAll();
    }

    private void assertToast(SoftAssert soft, String text) {

        try {

            System.out.println(
                    "Toast: " + Toast.waitForMessage(page(), text));

        } catch (AssertionError error) {

            soft.fail(error.getMessage());
        }
    }
}