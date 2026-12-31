package tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utilities.ConfigReader;
public class Class5_BugRegressionTest extends ShoppingSupport {
    // Candidate defect: the duplicate-cart message in deployed frontend differs from the assignment.
    @Test public void verifyDuplicateCartWarningAndQuantity(){
        HomePage home=registerAndLogin();
        String item=ConfigReader.get("racquet");
        home.addProduct(item);home.verifyCartItem(item);
        int before=home.cartQuantity(item);
        Assert.assertEquals(before,1,"Fresh cart should contain quantity 1");
        home.addProduct(item);
        org.testng.asserts.SoftAssert soft=new org.testng.asserts.SoftAssert();
        try{
            String actual=Toast.waitForMessage(page(),ConfigReader.get("expectedDuplicateMessage"));
        System.out.println("Duplicate message: "+actual);
        }catch(AssertionError e){soft.fail(e.getMessage());}
        soft.assertEquals(home.cartQuantity(item),before,"Duplicate click changed quantity");
        soft.assertEquals(home.cartImageCount(item),1,"Duplicate cart line");
        soft.assertAll();
    }
}
