package tests;
import base.BaseTest;
import pages.HomePage;
import utilities.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
public class Class3_PageValidationTest extends BaseTest {
    @Test public void verifySearchPlaceholder(){
        Assert.assertEquals(new HomePage(page()).placeholder(),ConfigReader.get("expectedPlaceholder"));
    }
    @Test public void verifyPageTitle(){
        Assert.assertEquals(page().title(),ConfigReader.get("expectedTitle"));
    }
    @Test public void verifySecureUrl(){
        Assert.assertTrue(page().url().startsWith("https://"),"URL not HTTPS");
    }
}
