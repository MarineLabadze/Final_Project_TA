package UITests;

import base.TestBase;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.DriverFactory;

//TEST CASE 4
public class LogoutTest extends TestBase {

    @Test
    public void submitLogoutTest() {
        navigateToHomePage();

        HomePage home = new HomePage(DriverFactory.getDriver());
        LoginPage loginPage = goToLoginPage(home);

        performLogin(loginPage, "newuser789@gmail.com", "newuser789");

        Assert.assertTrue(loginPage.isLoggedInVisible(),
                "Logged in text is not visible!!");

        performLogout(home);

        verifyLoginPageVisibleAfterLogout(home);
    }

    @Step("Navigate to home page")
    private void navigateToHomePage() {
        DriverFactory.getDriver().get("http://automationexercise.com");
    }

    @Step("Go to login page")
    private LoginPage goToLoginPage(HomePage home) {
        return home.goToLogin();
    }

    @Step("Login with email: {email}")
    private void performLogin(LoginPage loginPage, String email, String password) {
        loginPage.enterEmail(email)
                .enterPassword(password)
                .clickLoginButton();
    }

    @Step("Perform logout")
    private void performLogout(HomePage home) {
        home.clickLogout();
    }

    @Step("Verify login page is visible after logout")
    private void verifyLoginPageVisibleAfterLogout(HomePage home) {
        LoginPage loginPage = home.goToLogin();
        Assert.assertTrue(loginPage.isLoginPageVisible(),
                "Login page is not visible after logout!!");
    }
}


