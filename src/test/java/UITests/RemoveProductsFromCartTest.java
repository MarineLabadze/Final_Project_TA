package UITests;

import base.TestBase;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.ProductPage;
import utils.DriverFactory;

//ADS MAY CAUSE THE FAILURE OF THIS TEST
//TEST CASE 17
public class RemoveProductsFromCartTest extends TestBase {

    @Test
    public void removeProductFromCart() {
        navigateToHomePage();

        HomePage homePage = new HomePage(DriverFactory.getDriver());
        verifyHomePageVisible(homePage);

        ProductPage productPage = new ProductPage(DriverFactory.getDriver());
        addFirstProduct(productPage);
        addSecondProductAndViewCart(productPage);

        CartPage cartPage = new CartPage(DriverFactory.getDriver());
        verifyTwoProductsInCart(cartPage);

        String firstProductId = getFirstProductId(cartPage);
        removeProduct(cartPage, firstProductId);

        verifyProductRemoved(cartPage, firstProductId);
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

    @Step("Hover and add first product to cart")
    private void addFirstProduct(ProductPage productPage) {
        productPage.hoverAndAddFirstProduct();
    }

    @Step("Hover and add second product to cart and view cart")
    private void addSecondProductAndViewCart(ProductPage productPage) {
        productPage.hoverAndAddSecondProductAndViewCart();
    }

    @Step("Verify that cart page is displayed with two products")
    private void verifyTwoProductsInCart(CartPage cartPage) {
        Assert.assertTrue(cartPage.areTwoProductsInCart(),
                "Two products are not in the cart");
    }

    @Step("Get first product ID from cart")
    private String getFirstProductId(CartPage cartPage) {
        return cartPage.getFirstProductId();
    }

    @Step("Remove product with ID: {firstProductId}")
    private void removeProduct(CartPage cartPage, String firstProductId) {
        cartPage.removeProductById(firstProductId);
    }

    @Step("Verify product with ID: {firstProductId} is removed from cart")
    private void verifyProductRemoved(CartPage cartPage, String firstProductId) {
        Assert.assertTrue(cartPage.isProductRemovedById(firstProductId),
                "First product was not removed from the cart");
    }
}
