package UITests;

import base.TestBase;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.DriverFactory;

//TEST CASE 3
@Epic("User Authentication")
@Feature("Login Functionality")
public class LoginFailTest extends TestBase {

    @Test(description = "TC03 - Login User with incorrect credentials")
    @Story("Login with Invalid Credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that user cannot login with incorrect email and password")
    public void submitLoginFailTest() {
        navigateToHomePage();

        HomePage home = new HomePage(DriverFactory.getDriver());
        LoginPage loginPage = home.goToLogin();

        Assert.assertTrue(loginPage.isLoginPageVisible(), "Login page is not visible!!");

        loginPage.enterEmail("wronguser@gmail.com")
                .enterPassword("wrongpass")
                .clickLoginButton();

        Assert.assertTrue(loginPage.isLoginErrorVisible(), "Login error text is not visible!!");
    }

    @Step("Navigate to homepage")
    private void navigateToHomePage() {
        DriverFactory.getDriver().get("http://automationexercise.com");
    }
}