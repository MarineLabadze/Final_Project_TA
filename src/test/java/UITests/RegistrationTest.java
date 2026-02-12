package UITests;

import base.TestBase;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegistrationPage;
import utils.DriverFactory;

//TEST CASE 1
public class RegistrationTest extends TestBase {

    @Test
    public void submitRegistrationTest() {
        navigateToHomePage();
        HomePage home = new HomePage(DriverFactory.getDriver());
        RegistrationPage regPage = navigateToRegistrationPage(home);
        verifyNewUserSignupVisible(regPage);
        enterSignupInformation(regPage, "Test User", "TestUser778@gmail.com");
        verifyAccountInfoVisible(regPage);
        fillAccountDetails(regPage);
        verifyAccountCreated(regPage);
        verifyLoggedIn(regPage);
        deleteAccount(regPage);
        verifyAccountDeleted(regPage);
    }

    @Step("Navigate to home page")
    private void navigateToHomePage() {
        DriverFactory.getDriver().get("http://automationexercise.com");
    }

    @Step("Navigate to registration page")
    private RegistrationPage navigateToRegistrationPage(HomePage home) {
        return home.goToRegistration();
    }

    @Step("Verify 'New User Signup!' is visible")
    private void verifyNewUserSignupVisible(RegistrationPage regPage) {
        Assert.assertTrue(regPage.isVisibleNewUser(),
                "New User Signup! is not visible!!");
    }

    @Step("Enter name: {name} and email: {email} and click signup")
    private void enterSignupInformation(RegistrationPage regPage, String name, String email) {
        regPage.enterName(name)
                .enterEmail(email)
                .clickSignUpButton();
    }

    @Step("Verify 'ENTER ACCOUNT INFORMATION' is visible")
    private void verifyAccountInfoVisible(RegistrationPage regPage) {
        Assert.assertTrue(regPage.isVisibleAccountInfo(),
                "Account Info is not visible!!");
    }

    @Step("Fill account details and address information")
    private void fillAccountDetails(RegistrationPage regPage) {
        regPage.selectTitleMrs()
                .enterPassword("Test123")
                .setDOB("17","June","2000")
                .selectNewsletter()
                .selectOffers()
                .enterFirstName("Test")
                .enterLastName("User")
                .enterCompany("Test Company")
                .enterAddress1("123 Test St")
                .enterAddress2("Suite 1")
                .selectCountry("Canada")
                .enterState("Ontario")
                .enterCity("Toronto")
                .enterZipCode("M5V1E3")
                .enterMobileNumber("1234567890")
                .clickCreateAccount();
    }

    @Step("Verify 'ACCOUNT CREATED!' is visible and click continue")
    private void verifyAccountCreated(RegistrationPage regPage) {
        Assert.assertTrue(regPage.isAccountCreatedVisible(),
                "Account Created text is not visible!!");
        regPage.clickContinue();
    }

    @Step("Verify 'Logged in as username' is visible")
    private void verifyLoggedIn(RegistrationPage regPage) {
        Assert.assertTrue(regPage.isLoggedInVisible(),
                "Logged in text is not visible!!");
    }

    @Step("Click 'Delete Account' button")
    private void deleteAccount(RegistrationPage regPage) {
        regPage.clickDeleteAccount();
    }

    @Step("Verify 'ACCOUNT DELETED!' is visible and click continue")
    private void verifyAccountDeleted(RegistrationPage regPage) {
        Assert.assertTrue(regPage.isAccountDeletedVisible(),
                "Account Deleted text is not visible!!");
        regPage.clickContinue();
    }
}