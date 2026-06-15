package Pages;

import BaseTest.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountCreatedPage extends BaseTest {

    public AccountCreatedPage() {
        PageFactory.initElements(driver, this);
    }

    // ----------------------------------------------

    @FindBy(css = "[data-qa='account-created']")
    public WebElement accountCreatedMessage;

    @FindBy(css = "[data-qa='continue-button']")
    public WebElement continueButton;

    // ----------------------------------------------

    public boolean isAccountCreatedMessageDisplayed() {
        return accountCreatedMessage.isDisplayed()
                && accountCreatedMessage.getText().contains("ACCOUNT CREATED");
    }

    public void clickOnContinueButton() {
        clickOnElement(continueButton);
    }
}
