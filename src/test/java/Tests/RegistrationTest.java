package Tests;

import BaseTest.BaseTest;
import Pages.AccountCreatedPage;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.SignupPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    HomePage homePage;
    LoginPage loginPage;
    SignupPage signupPage;
    AccountCreatedPage accountCreatedPage;

    // ----------------------------------------------

    @Test (priority = 1)
    public void tc01UserCanRegisterWithValidMandatoryFields() {

        homePage = new HomePage();
        loginPage = new LoginPage();
        signupPage = new SignupPage();
        accountCreatedPage = new AccountCreatedPage();

        String email = "testenv" + System.nanoTime() + "@gmail.com";

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", email);

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(accountCreatedPage.isAccountCreatedMessageDisplayed());
        accountCreatedPage.clickOnContinueButton();

        Assert.assertTrue(homePage.isLogoutDisplayed());
        Assert.assertTrue(homePage.isDeleteAccountDisplayed());

        homePage.clickOnDeleteAccountLink();
        Assert.assertTrue(homePage.isAccountDeletedMessageDisplayed());
        homePage.clickOnContinueButton();
    }

    @Test (priority = 2)
    public void tc02UserCannotSignupWithExistingEmail() {

        homePage = new HomePage();
        loginPage = new LoginPage();
        signupPage = new SignupPage();
        accountCreatedPage = new AccountCreatedPage();

        String email = "testenv" + System.nanoTime() + "@gmail.com";

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", email);

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        accountCreatedPage.clickOnContinueButton();
        homePage.clickOnLogoutLink();

        // Attempt to sign up again using the same email that already exists
        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", email);

        Assert.assertTrue(
                loginPage.isDuplicateEmailErrorDisplayed());

        // Log in and delete the account so the email is free for future runs
        loginPage.login(email, "testenv1408");
        homePage.clickOnDeleteAccountLink();
        Assert.assertTrue(homePage.isAccountDeletedMessageDisplayed());
        homePage.clickOnContinueButton();
    }

    @Test (priority = 3)
    public void tc03UserCanDeleteAccountAndReuseEmailForSignup() {

        homePage = new HomePage();
        loginPage = new LoginPage();
        signupPage = new SignupPage();
        accountCreatedPage = new AccountCreatedPage();

        String email = "testenv" + System.nanoTime() + "@gmail.com";

        // Register and immediately delete the account
        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", email);

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        accountCreatedPage.clickOnContinueButton();

        homePage.clickOnDeleteAccountLink();
        Assert.assertTrue(homePage.isAccountDeletedMessageDisplayed());
        homePage.clickOnContinueButton();

        // After deletion the same email should be accepted for a new signup
        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", email);

        Assert.assertEquals(signupPage.getNameValue(), "Luka");
        Assert.assertEquals(signupPage.getEmailValue(), email);
    }

    @Test (priority = 4)
    public void tc04UserCannotSignupWhenInitialNameIsEmpty() {

        loginPage = new LoginPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.inputSignupEmail("testenv" + System.nanoTime() + "@gmail.com");
        loginPage.clickOnSignupButton();

        Assert.assertTrue(loginPage.isFieldInvalid(loginPage.signupNameField));
        Assert.assertFalse(loginPage.getFieldValidationMessage(loginPage.signupNameField).isBlank());
    }

    @Test (priority = 5)
    public void tc05UserCannotSignupWhenInitialEmailIsEmpty() {

        loginPage = new LoginPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.inputSignupName("Luka");
        loginPage.clickOnSignupButton();

        Assert.assertTrue(loginPage.isFieldInvalid(loginPage.signupEmailField));
        Assert.assertFalse(loginPage.getFieldValidationMessage(loginPage.signupEmailField).isBlank());
    }

    @Test (priority = 6)
    public void tc06UserCannotSignupWithInvalidEmailFormat() {

        loginPage = new LoginPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.inputSignupName("Luka");
        loginPage.inputSignupEmail("luka@.gmail.com");
        loginPage.clickOnSignupButton();

        Assert.assertTrue(loginPage.isFieldInvalid(loginPage.signupEmailField));
        Assert.assertFalse(loginPage.getFieldValidationMessage(loginPage.signupEmailField).isBlank());
    }

    @Test (priority = 7)
    public void tc07UserCannotRegisterWhenPasswordIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.passwordField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.passwordField).isBlank());
    }

    @Test (priority = 8)
    public void tc08UserCannotRegisterWhenAccountNameIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.nameField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.nameField).isBlank());
    }

    @Test  (priority = 9)
    public void tc09UserCannotRegisterWhenFirstNameIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.firstNameField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.firstNameField).isBlank());
    }

    @Test  (priority = 10)
    public void tc10UserCannotRegisterWhenLastNameIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.lastNameField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.lastNameField).isBlank());
    }

    @Test  (priority = 11)
    public void tc11UserCannotRegisterWhenAddressIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.addressField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.addressField).isBlank());
    }

    @Test  (priority = 12)
    public void tc12UserCannotRegisterWhenStateIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.stateField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.stateField).isBlank());
    }

    @Test   (priority = 13)
    public void tc13UserCannotRegisterWhenCityIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.cityField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.cityField).isBlank());
    }

    @Test  (priority = 14)
    public void tc14UserCannotRegisterWhenZipcodeIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("");
        signupPage.inputMobileNumber("16474567890");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.zipcodeField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.zipcodeField).isBlank());
    }

    @Test  (priority = 15)
    public void tc15UserCannotRegisterWhenMobileNumberIsEmpty() {

        loginPage = new LoginPage();
        signupPage = new SignupPage();

        driver.navigate().to("https://automationexercise.com/login");
        loginPage.signup("Luka", "testenv" + System.nanoTime() + "@gmail.com");

        signupPage.clickOnMrTitleCircle();
        signupPage.inputName("Luka");
        signupPage.inputPassword("testenv1408");
        signupPage.inputFirstName("Luka");
        signupPage.inputLastName("Lukic");
        signupPage.inputAddress("1850 Bloor Street East");
        signupPage.selectCountry("Canada");
        signupPage.inputState("Ontario");
        signupPage.inputCity("Toronto");
        signupPage.inputZipcode("l4x 1t3");
        signupPage.inputMobileNumber("");
        signupPage.clickOnCreateAccountButton();

        Assert.assertTrue(signupPage.isFieldInvalid(signupPage.mobileNumberField));
        Assert.assertFalse(signupPage.getFieldValidationMessage(signupPage.mobileNumberField).isBlank());
    }
}