package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private By loginText = By.xpath("//h2[text()='Login to your account']");
    private By emailInputLogin = By.xpath("//input[@data-qa='login-email']");
    private By passwordInput = By.name("password");
    private By loginButton = By.xpath("//button[@data-qa='login-button']");
    private By loggedInText = By.xpath("//li/a[contains(text(),'Logged in as')]");
    private By loginErrorText = By.xpath("//p[text()='Your email or password is incorrect!']");
    private By deleteAccountButton = By.xpath("//a[@href='/delete_account']");
    private By AccountDeletedVisible =By.xpath("//*[text()='Account Deleted!']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginPageVisible() {
        return isVisible(loginText);
    }

    public LoginPage enterEmail(String email) {
        type(emailInputLogin, email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public LoginPage clickLoginButton() {
        click(loginButton);
        return this;
    }

    public boolean isLoggedInVisible() {
        return isVisible(loggedInText);
    }

    public boolean isLoginErrorVisible() {
        return isVisible(loginErrorText);
    }

    public LoginPage clickDeleteAccount() {
        click(deleteAccountButton);
        return this;
    }

    public Boolean isAccountDeletedVisible() {
         return isVisible(AccountDeletedVisible);
    }
}

