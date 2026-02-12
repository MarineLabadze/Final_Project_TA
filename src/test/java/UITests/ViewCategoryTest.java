package UITests;

import base.TestBase;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.DriverFactory;

//TEST CASE 18
public class ViewCategoryTest extends TestBase {

    @Test
    public void viewCategoryProducts() {
        navigateToHomePage();

        HomePage homePage = new HomePage(DriverFactory.getDriver());
        verifyHomePageVisible(homePage);

        verifyCategorySidebarVisible(homePage);

        clickWomenCategoryAndVerify(homePage);

        clickMenCategoryAndVerify(homePage);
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

    @Step("Verify categories sidebar is visible on left side")
    private void verifyCategorySidebarVisible(HomePage homePage) {
        Assert.assertTrue(homePage.isCategorySidebarVisible(),
                "Categories are not visible");
    }

    @Step("Click on 'Women' category and verify 'WOMEN - TOPS PRODUCTS' page is displayed")
    private void clickWomenCategoryAndVerify(HomePage homePage) {
        homePage.clickWomenCategory();
        Assert.assertTrue(homePage.isTopCategoryTextVisible(),
                "WOMEN - TOPS PRODUCTS text is not visible");
    }

    @Step("Click on 'Men' category and verify 'MEN - JEANS PRODUCTS' page is displayed")
    private void clickMenCategoryAndVerify(HomePage homePage) {
        homePage.clickMenCategory();
        Assert.assertTrue(homePage.isJeansCategoryTextVisible(),
                "Men - Jeans Products text is not visible");
    }
}