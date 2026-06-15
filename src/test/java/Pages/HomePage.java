package Pages;

import BaseTest.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseTest {

    public HomePage() {
        PageFactory.initElements(driver, this);
    }

    // ----------------------------------------------

    @FindBy(xpath = "//a[contains(.,'Signup / Login')]")
    public WebElement signupLoginLink;

    @FindBy(xpath = "//a[contains(.,'Logout')]")
    public WebElement logoutLink;

    @FindBy(xpath = "//a[contains(.,'Delete Account')]")
    public WebElement deleteAccountLink;

    @FindBy(css = "[data-qa='account-deleted']")
    public WebElement accountDeletedMessage;

    @FindBy(css = "[data-qa='continue-button']")
    public WebElement continueButton;

    // ----------------------------------------------


    public boolean isLogoutDisplayed() {
        return logoutLink.isDisplayed();
    }

    public boolean isDeleteAccountDisplayed() {
        return deleteAccountLink.isDisplayed();
    }

    public void clickOnLogoutLink() {
        clickOnElement(logoutLink);
    }

    public void clickOnDeleteAccountLink() {
        clickOnElement(deleteAccountLink);
    }

    public boolean isAccountDeletedMessageDisplayed() {
        return accountDeletedMessage.isDisplayed()
                && accountDeletedMessage.getText().contains("ACCOUNT DELETED");
    }

    public void clickOnContinueButton() {
        clickOnElement(continueButton);
    }
}
