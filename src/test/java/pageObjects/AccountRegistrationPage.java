package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "input-firstname")
    WebElement txtFirstName;

    @FindBy(id = "input-lastname")
    WebElement txtLastName;

    @FindBy(id = "input-email")
    WebElement txtEmail;

    @FindBy(id = "input-telephone")
    WebElement txtPhone;

    @FindBy(id = "input-password")
    WebElement txtPassword;

    @FindBy(id = "input-confirm")
    WebElement txtConfirmPassword;

    @FindBy(name = "agree")
    WebElement chkAgree;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;

    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;

    public void enterFirstName(String fname) {
        type(txtFirstName, fname);
    }

    public void enterLastName(String lname) {
        type(txtLastName, lname);
    }

    public void enterEmail(String email) {
        type(txtEmail, email);
    }

    public void enterPhone(String phone) {
        type(txtPhone, phone);
    }

    public void enterPassword(String pwd) {
        type(txtPassword, pwd);
    }

    public void confirmPassword(String pwd) {
        type(txtConfirmPassword, pwd);
    }

    public void clickAgree() {
        if (!chkAgree.isSelected()) {
            click(chkAgree);
        }
    }

    public void clickContinue() {
        click(btnContinue);
    }

    public String getConfirmationMessage() {
        return getText(msgConfirmation);
    }

    // ⭐ Business method
    public void registerUser(String fname, String lname, String email,
                              String phone, String pwd) {

        enterFirstName(fname);
        enterLastName(lname);
        enterEmail(email);
        enterPhone(phone);
        enterPassword(pwd);
        confirmPassword(pwd);
        clickAgree();
        clickContinue();
    }
}