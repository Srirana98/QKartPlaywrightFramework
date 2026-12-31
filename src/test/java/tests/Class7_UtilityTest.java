package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Toast;
import utilities.ConfigReader;

public class Class7_UtilityTest {
    @Test public void verifyConfiguration() {
        Assert.assertTrue(ConfigReader.get("url").startsWith("https://"));
        Assert.assertEquals(ConfigReader.get("expectedTitle"), "QKart");
        Assert.assertTrue(ConfigReader.number("timeout") > 0);
    }
    @Test public void normalizesToastWhitespaceAndCase() {
        Assert.assertEquals(Toast.normalize("  Product   Added. "), "product added");
    }
    @Test public void wordingMismatchIsNotIgnored() {
        Assert.assertNotEquals(Toast.normalize("Item Already Added in cart use the cart sidebar to update and delete the item"),
                Toast.normalize("Item already in cart. Use the cart sidebar to update quantity or remove item."));
    }
}
