package UITests;

import base.TestBase;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.DriverFactory;

//TEST CASE 10
public class SubscriptionVerificationTest extends TestBase {

    @Test
    public void verifySubscription() {
        navigateToHomePage();

        HomePage homePage = new HomePage(DriverFactory.getDriver());
        verifyHomePageVisible(homePage);

        scrollToFooter(homePage);

        verifySubscriptionTitleVisible(homePage);

        subscribeWithEmail(homePage, "testAuto123@mail.com");

        verifySubscriptionSuccess(homePage);
    }

    @Step("Navigate to home page")
    private void navigateToHomePage() {
        DriverFactory.getDriver().get("http://automationexercise.com");
    }

    @Step("Verify home page is visible")
    private void verifyHomePageVisible(HomePage homePage) {
        Assert.assertTrue(homePage.isHomePageVisible(),
                "Home page is not visible");
    }

    @Step("Scroll down to footer")
    private void scrollToFooter(HomePage homePage) {
        homePage.scrollToFooter();
    }

    @Step("Verify 'SUBSCRIPTION' text is visible")
    private void verifySubscriptionTitleVisible(HomePage homePage) {
        Assert.assertTrue(homePage.isSubscriptionTitleVisible(),
                "'SUBSCRIPTION' text is not visible");
    }

    @Step("Enter email: {email} in subscription input and click subscribe")
    private void subscribeWithEmail(HomePage homePage, String email) {
        homePage.subscribeWithEmail(email);
    }

    @Step("Verify subscription success message is visible")
    private void verifySubscriptionSuccess(HomePage homePage) {
        Assert.assertTrue(homePage.isSubscriptionSuccessMessageVisible(),
                "Subscription success message is not visible");
    }
}
