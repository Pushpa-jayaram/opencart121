package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "My Account")
    WebElement lnkMyAccount;

    @FindBy(linkText = "Register")
    WebElement lnkRegister;
    
    @FindBy(linkText = "Login")
    WebElement btnLogin;

    public void clickMyAccount() {
        click(lnkMyAccount);
    }

    public void clickRegister() {
        click(lnkRegister);
    }
    public void clickLogin() {
        click(btnLogin);
    }
}