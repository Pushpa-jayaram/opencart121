package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	public  MyAccountPage(WebDriver driver) {
		super(driver);
	}
@FindBy(xpath="//div[@id='account-account']")
WebElement msgMyaccount;

@FindBy(linkText="Logout")
WebElement btnLogout;


public boolean myAccountmsgstatus() {
	try {
	return msgMyaccount.isDisplayed();
	}
	catch(Exception e) {
		return false;
	}
}

public void logOut() {
click(btnLogout);
}

}
