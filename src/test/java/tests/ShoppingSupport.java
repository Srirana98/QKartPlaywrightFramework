package tests;
import base.BaseTest;
import pages.*;
import utilities.ConfigReader;
import java.util.UUID;
abstract class ShoppingSupport extends BaseTest {
    protected HomePage registerAndLogin(){
        // Fresh unique account for each run and each parallel browser. No personal information.
        String username="qakart"+UUID.randomUUID().toString().replace("-","").substring(0,12);
        String password=ConfigReader.get("registerPassword");
        LoginPage login=new HomePage(page()).openRegister().register(username,password);
        System.out.println("Fresh demo account registered: "+username);
        HomePage home=login.login(username,password);
        home.awaitProducts();return home;
    }
}
