package UITests;

import base.TestBase;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.ProductDetailPage;
import utils.DriverFactory;

//TEST CASE 8
public class ProductsTest extends TestBase {

    @Test
    public void verifyAllProductsAndDetails() {
        navigateToHomePage();

        HomePage home = new HomePage(DriverFactory.getDriver());
        verifyHomePageVisible(home);

        navigateToProductsPage(home);

        ProductPage productsPage = new ProductPage(DriverFactory.getDriver());
        verifyAllProductsPageVisible(productsPage);
        verifyProductsListVisible(productsPage);

        ProductDetailPage productDetailPage = viewFirstProduct(productsPage);
        verifyProductDetails(productDetailPage);
    }

    @Step("Navigate to home page")
    private void navigateToHomePage() {
        DriverFactory.getDriver().get("http://automationexercise.com");
    }

    @Step("Verify home page is visible")
    private void verifyHomePageVisible(HomePage home) {
        Assert.assertTrue(home.isHomePageVisible(),
                "Home page is not visible!!");
    }

    @Step("Navigate to products page")
    private void navigateToProductsPage(HomePage home) {
        home.clickProductsButton();
    }

    @Step("Verify 'ALL PRODUCTS' page is visible")
    private void verifyAllProductsPageVisible(ProductPage productsPage) {
        Assert.assertTrue(productsPage.isAllProductsVisible(),
                "ALL PRODUCTS page is not visible!!");
    }

    @Step("Verify products list is visible")
    private void verifyProductsListVisible(ProductPage productsPage) {
        Assert.assertTrue(productsPage.isProductsListVisible(),
                "Products list is not visible!!");
    }

    @Step("Click on 'View Product' of first product")
    private ProductDetailPage viewFirstProduct(ProductPage productsPage) {
        return productsPage.clickFirstViewProduct();
    }

    @Step("Verify all product details are visible")
    private void verifyProductDetails(ProductDetailPage productDetailPage) {
        Assert.assertTrue(productDetailPage.isProductNameVisible(),
                "Product name is not visible!!");
        Assert.assertTrue(productDetailPage.isProductCategoryVisible(),
                "Product category is not visible!!");
        Assert.assertTrue(productDetailPage.isProductPriceVisible(),
                "Product price is not visible!!");
        Assert.assertTrue(productDetailPage.isProductAvailabilityVisible(),
                "Product availability is not visible!!");
        Assert.assertTrue(productDetailPage.isProductConditionVisible(),
                "Product condition is not visible!!");
        Assert.assertTrue(productDetailPage.isProductBrandVisible(),
                "Product brand is not visible!!");
    }
}
