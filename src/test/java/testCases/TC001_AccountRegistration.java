package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import  testBase.BaseClass;
public class TC001_AccountRegistration extends BaseClass {

    @Test(groups= {"master"})
    public void verify_Account_Registration() {

	
	logger.info("Test Started");
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickRegister();
        logger.info("register button clicked");
        AccountRegistrationPage ar = new AccountRegistrationPage(driver);

        String password = randomAlphaNum();

        ar.registerUser(
                randomString(),
                randomString(),
                randomString() + "@gmail.com",
                randomNum(),
                password
        );

        String confirmMsg = ar.getConfirmationMessage();
        Assert.assertEquals(confirmMsg, "Your Account Has Been Created!");
}
}