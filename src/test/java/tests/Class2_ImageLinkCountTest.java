package tests;
import base.BaseTest;
import pages.HomePage;
import utilities.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
public class Class2_ImageLinkCountTest extends BaseTest {
    @Test public void verifyTotalImages(){
        int actual=new HomePage(page()).imageCount();
        System.out.println("Total number of DOM images: "+actual);
        Assert.assertEquals(actual,ConfigReader.number("expectedImages"),"Homepage image count");
    }
    @Test public void verifyTotalLinks(){
        int actual=new HomePage(page()).linkCount();
        System.out.println("Total number of DOM links: "+actual);
        Assert.assertEquals(actual,ConfigReader.number("expectedLinks"),"Homepage link count");
    }
}
