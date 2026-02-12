package UITests;

import base.TestBase;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegistrationPage;
import utils.DriverFactory;

//TEST CASE 5
public class RegisterExistingEmailTest extends TestBase {

    @Test
    public void registerWithExistingEmail() {
        navigateToHomePage();

        HomePage home = new HomePage(DriverFactory.getDriver());
        RegistrationPage regPage = navigateToRegistrationPage(home);

        verifyNewUserSignupVisible(regPage);

        attemptSignupWithExistingEmail(regPage, "User", "newuser789@gmail.com");

        verifyExistingEmailError(regPage);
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
    private void attemptSignupWithExistingEmail(RegistrationPage regPage, String name, String email) {
        regPage.enterName(name)
                .enterEmail(email)
                .clickSignUpButton();
    }

    @Step("Verify error message for existing email is visible")
    private void verifyExistingEmailError(RegistrationPage regPage) {
        Assert.assertTrue(regPage.isExistingEmailErrorVisible(),
                "Existing email error message is not visible!!");
    }
}