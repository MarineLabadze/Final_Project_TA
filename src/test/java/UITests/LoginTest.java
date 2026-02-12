package UITests;

import base.TestBase;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.DriverFactory;

//TEST CASE 2
@Epic("User Authentication")
@Feature("Login and Account Management")
public class LoginTest extends TestBase {

    @Test(description = "TC02 - Login User with correct credentials and delete account")
    @Story("Successful Login and Account Deletion")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that user can login with valid credentials and successfully delete their account")
    public void submitLoginTest() {
        navigateToHomePage();

        HomePage home = new HomePage(DriverFactory.getDriver());
        LoginPage loginPage = home.goToLogin();

        Assert.assertTrue(loginPage.isLoginPageVisible(), "Login page is not visible!!");

        loginPage.enterEmail("test123@gmail.com")
                .enterPassword("password")
                .clickLoginButton();

        Assert.assertTrue(loginPage.isLoggedInVisible(), "Logged in text is not visible!!");

        loginPage.clickDeleteAccount();

        Assert.assertTrue(loginPage.isAccountDeletedVisible(), "Account Deleted text is not visible!!");
    }

    @Step("Navigate to homepage")
    private void navigateToHomePage() {
        DriverFactory.getDriver().get("http://automationexercise.com");
    }
}
