package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	@Test(groups= {"sanity"})
	public void loginTest() {
		logger.info("**********TC002 started**********************************");
		try{
			HomePage hp= new HomePage(driver);
		
hp.clickMyAccount();
hp.clickLogin();

LoginPage lp= new LoginPage(driver);
lp.enterEmail(p.getProperty("email"));
lp.enterPassword(p.getProperty("password"));
lp.clickLogin();
MyAccountPage acc= new MyAccountPage(driver);
boolean status=acc.myAccountmsgstatus();

//Assert.assertEquals(status, true,"login failed");

Assert.assertTrue(status);
if (status) {
    acc.logOut(); // ✅ safe logout
}

} catch (Exception e) {
logger.error("Test failed: " + e.getMessage());
Assert.fail();
}

	
	}
	}

