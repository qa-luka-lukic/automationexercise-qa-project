package Pages;

import BaseTest.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseTest {

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    // ----------------------------------------------

    @FindBy(css = "[data-qa='signup-name']")
    public WebElement signupNameField;

    @FindBy(css = "[data-qa='signup-email']")
    public WebElement signupEmailField;

    @FindBy(css = "[data-qa='signup-button']")
    public WebElement signupButton;

    @FindBy(css = "[data-qa='login-email']")
    public WebElement loginEmailField;

    @FindBy(css = "[data-qa='login-password']")
    public WebElement loginPasswordField;

    @FindBy(css = "[data-qa='login-button']")
    public WebElement loginButton;

    @FindBy(xpath = "//*[contains(text(),'Email Address already exist')]")
    public WebElement duplicateEmailError;

    // ----------------------------------------------

    public void inputSignupName(String name) {
        signupNameField.clear();
        signupNameField.sendKeys(name);
    }

    public void inputSignupEmail(String email) {
        signupEmailField.clear();
        signupEmailField.sendKeys(email);
    }

    public void clickOnSignupButton() {
        clickOnElement(signupButton);
    }

    public void signup(String name, String email) {
        inputSignupName(name);
        inputSignupEmail(email);
        clickOnSignupButton();
    }

    public void inputLoginEmail(String email) {
        loginEmailField.clear();
        loginEmailField.sendKeys(email);
    }

    public void inputLoginPassword(String password) {
        loginPasswordField.clear();
        loginPasswordField.sendKeys(password);
    }

    public void clickOnLoginButton() {
        clickOnElement(loginButton);
    }

    public void login(String email, String password) {
        inputLoginEmail(email);
        inputLoginPassword(password);
        clickOnLoginButton();
    }

    public boolean isDuplicateEmailErrorDisplayed() {
        return duplicateEmailError.isDisplayed();
    }

    public boolean isFieldInvalid(WebElement field) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Boolean isValid = (Boolean) js.executeScript("return arguments[0].checkValidity();", field);
        return Boolean.FALSE.equals(isValid);
    }

    public String getFieldValidationMessage(WebElement field) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        return (String) js.executeScript("return arguments[0].validationMessage;", field);
    }
}
