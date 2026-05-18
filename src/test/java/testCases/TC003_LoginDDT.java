package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    @Test(dataProvider = "LoginData",
    	    dataProviderClass = DataProviders.class,
    	    groups= {"master"},
    	   description = "Login test with multiple datasets"
    		)
    public void loginTest(String Username, String password, String expresult) {

        logger.info("********** TC003 Login DDT Started **********");

        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickLogin();

        LoginPage lp = new LoginPage(driver);

        // ✅ FIX: Use DataProvider values
        lp.enterEmail(Username);
        lp.enterPassword(password);
        lp.clickLogin();

        MyAccountPage acc = new MyAccountPage(driver);
        boolean status = acc.myAccountmsgstatus();

        // ✅ VALID scenario
        if (expresult.equalsIgnoreCase("valid")) {

            if (status == true) {
                acc.logOut();
                Assert.assertTrue(true);
            } else {
                Assert.fail("Expected valid login but failed");
            }
        }

        // ✅ INVALID scenario
        else if (expresult.equalsIgnoreCase("invalid")) {

            if (status == true) {
                acc.logOut();
                Assert.fail("Expected invalid login but passed");
            } else {
                Assert.assertTrue(true);
            }
        }
    }
}