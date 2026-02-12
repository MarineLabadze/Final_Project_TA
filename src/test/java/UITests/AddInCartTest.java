package UITests;

import base.TestBase;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.DriverFactory;

//TEST CASE 12
@Epic("E-commerce Shopping")
@Feature("Shopping Cart Management")
public class AddInCartTest extends TestBase {

    @Test(description = "TC12 - Add Products in Cart")
    @Story("Add Multiple Products to Cart")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that user can add multiple products to cart and verify their details (price, quantity, total)")
    public void addProductsInCart() {
        navigateToHomePage();

        HomePage homePage = new HomePage(DriverFactory.getDriver());
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible");

        ProductPage productPage = new ProductPage(DriverFactory.getDriver());
        homePage.clickProductsButton();

        Assert.assertTrue(productPage.isAllProductsVisible(), "Products page not visible");

        productPage.hoverAndAddFirstProduct();
        productPage.hoverAndAddSecondProductAndViewCart();

        CartPage cartPage = new CartPage(DriverFactory.getDriver());
        Assert.assertTrue(cartPage.areTwoProductsInCart(), "Both products are not added");
        Assert.assertTrue(cartPage.isPriceVisible(), "Product prices are not visible");
        Assert.assertTrue(cartPage.isQuantityVisible(), "Product quantities are not visible");
        Assert.assertTrue(cartPage.isTotalVisible(), "Total prices are not visible");
    }

    @Step("Navigate to homepage")
    private void navigateToHomePage() {
        DriverFactory.getDriver().get("http://automationexercise.com");
    }
}
