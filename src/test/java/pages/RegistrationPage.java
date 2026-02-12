package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegistrationPage extends BasePage {

    private By newUserText = By.xpath("//h2[text()='New User Signup!']");
    private By nameInput = By.name("name");
    private By emailInputSignUp = By.xpath("//input[@data-qa='signup-email']");
    private By signUpButton = By.xpath("//button[@data-qa='signup-button']");
    private By accountInfoText = By.xpath("//h2/b[text()='Enter Account Information']");
    private By titleMrs = By.id("id_gender2");
    private By passwordInput = By.id("password");
    private By daysDropDown = By.id("days");
    private By monthsDropDown = By.id("months");
    private By yearsDropDown = By.id("years");
    private By newsletterCheckBox = By.id("newsletter");
    private By offersCheckBox = By.id("optin");
    private By firstNameInput = By.id("first_name");
    private By lastNameInput = By.id("last_name");
    private By companyInput = By.id("company");
    private By address1Input = By.id("address1");
    private By address2Input = By.id("address2");
    private By countryDropDown = By.id("country");
    private By stateInput = By.id("state");
    private By cityInput = By.id("city");
    private By zipCodeInput = By.id("zipcode");
    private By mobileNumber = By.id("mobile_number");
    private By createAccountBtn = By.xpath("//button[@data-qa='create-account']");
    private By accountCreatedText = By.xpath("//h2/b[text()='Account Created!']");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");
    private By loggedInText = By.xpath("//li/a[contains(text(),'Logged in as')]");
    private By deleteAccountButton = By.xpath("//a[@href='/delete_account']");
    private By accountDeletedText = By.xpath("//h2/b[text()='Account Deleted!']");
    private By existingEmailErrorText = By.xpath("//p[text()='Email Address already exist!']");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isVisibleNewUser() {
        return isVisible(newUserText);
    }

    public RegistrationPage enterName(String name) {
        type(nameInput, name);
        return this;
    }

    public RegistrationPage enterEmail(String email) {
        type(emailInputSignUp, email);
        return this;
    }

    public RegistrationPage clickSignUpButton() {
        click(signUpButton);
        return this;
    }

    public boolean isVisibleAccountInfo() {
        return isVisible(accountInfoText);
    }

    public RegistrationPage selectTitleMrs() {
        click(titleMrs);
        return this;
    }

    public RegistrationPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public RegistrationPage setDOB(String day, String month, String year) {
        selectByVisibleText(daysDropDown, day);
        selectByVisibleText(monthsDropDown, month);
        selectByVisibleText(yearsDropDown, year);
        return this;
    }

    public RegistrationPage selectNewsletter() {
        click(newsletterCheckBox);
        return this;
    }

    public RegistrationPage selectOffers() {
        click(offersCheckBox);
        return this;
    }

    public RegistrationPage enterFirstName(String firstName) {
        type(firstNameInput, firstName);
        return this;
    }

    public RegistrationPage enterLastName(String lastName) {
        type(lastNameInput, lastName);
        return this;
    }

    public RegistrationPage enterCompany(String company) {
        type(companyInput, company);
        return this;
    }

    public RegistrationPage enterAddress1(String address1) {
        type(address1Input, address1);
        return this;
    }

    public RegistrationPage enterAddress2(String address2) {
        type(address2Input, address2);
        return this;
    }

    public RegistrationPage selectCountry(String country) {
        selectByVisibleText(countryDropDown, country);
        return this;
    }

    public RegistrationPage enterState(String state) {
        type(stateInput, state);
        return this;
    }

    public RegistrationPage enterCity(String city) {
        type(cityInput, city);
        return this;
    }

    public RegistrationPage enterZipCode(String zip) {
        type(zipCodeInput, zip);
        return this;
    }

    public RegistrationPage enterMobileNumber(String mobile) {
        type(mobileNumber, mobile);
        return this;
    }

    public RegistrationPage clickCreateAccount() {
        click(createAccountBtn);
        return this;
    }

    public boolean isAccountCreatedVisible() {
        return isVisible(accountCreatedText);
    }

    public RegistrationPage clickContinue() {
        click(continueButton);
        return this;
    }

    public boolean isLoggedInVisible() {
        return isVisible(loggedInText);
    }

    public RegistrationPage clickDeleteAccount() {
        click(deleteAccountButton);
        return this;
    }

    public boolean isAccountDeletedVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(accountDeletedText));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isExistingEmailErrorVisible() {
        return isVisible(existingEmailErrorText);
    }
}

