package Pages;

import BaseTest.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SignupPage extends BaseTest {

    public SignupPage() {
        PageFactory.initElements(driver, this);
    }

    // ----------------------------------------------

    @FindBy(id = "id_gender1")
    public WebElement mrTitleCircle;

    @FindBy(id = "name")
    public WebElement nameField;

    @FindBy(id = "email")
    public WebElement emailField;

    @FindBy(id = "password")
    public WebElement passwordField;

    @FindBy(id = "first_name")
    public WebElement firstNameField;

    @FindBy(id = "last_name")
    public WebElement lastNameField;

    @FindBy(id = "address1")
    public WebElement addressField;

    @FindBy(id = "country")
    public WebElement countryDropdown;

    @FindBy(id = "state")
    public WebElement stateField;

    @FindBy(id = "city")
    public WebElement cityField;

    @FindBy(id = "zipcode")
    public WebElement zipcodeField;

    @FindBy(id = "mobile_number")
    public WebElement mobileNumberField;
    @FindBy(css = "[data-qa='create-account']")
    public WebElement createAccountButton;


    // ----------------------------------------------


    public void clickOnMrTitleCircle() {
        clickOnElement(mrTitleCircle);
    }


    public WebElement getNameValue() {
        return nameField;
    }

    public WebElement getEmailValue() {
        return emailField;
    }

    public boolean isEmailFieldLocked() {
        return !emailField.isEnabled();
    }

    public void inputName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void inputPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void inputFirstName(String firstName) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void inputLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void inputAddress(String address) {
        addressField.clear();
        addressField.sendKeys(address);
    }

    public void selectCountry(String country) {
        scrollToElement(countryDropdown);
        new Select(countryDropdown).selectByVisibleText(country);
    }

    public void inputState(String state) {
        stateField.clear();
        stateField.sendKeys(state);
    }

    public void inputCity(String city) {
        cityField.clear();
        cityField.sendKeys(city);
    }

    public void inputZipcode(String zipcode) {
        zipcodeField.clear();
        zipcodeField.sendKeys(zipcode);
    }

    public void inputMobileNumber(String mobileNumber) {
        mobileNumberField.clear();
        mobileNumberField.sendKeys(mobileNumber);
    }

    public void clickOnCreateAccountButton() {
        clickOnElement(createAccountButton);


    }
//--------------------------------------------------------------------

    // PRIVREMENO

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
