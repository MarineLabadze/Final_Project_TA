package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ProductPage extends BasePage {

    private By allProductsTitle = By.xpath("//h2[text()='All Products']");
    private By productsList = By.cssSelector(".features_items .col-sm-4");
    private By firstViewProductButton =
            By.xpath("(//a[text()='View Product'])[1]");
    private By firstProduct =
            By.xpath("(//div[@class='product-image-wrapper'])[1]");
    private By secondProduct =
            By.xpath("(//div[@class='product-image-wrapper'])[2]");
    private By firstAddToCart =
            By.xpath("(//a[contains(@class,'add-to-cart')])[1]");
    private By secondAddToCart =
            By.xpath("(//a[contains(@class,'add-to-cart')])[3]");
    private By continueShoppingBtn =
            By.xpath("//button[text()='Continue Shopping']");
    private By viewCartBtn =
            By.xpath("//u[text()='View Cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    //TEST CASE 8
    public boolean isAllProductsVisible() {
        return isVisible(allProductsTitle);
    }

    public boolean isProductsListVisible() {
        return isVisible(productsList);
    }

    public ProductDetailPage clickFirstViewProduct() {
        WebElement viewBtn = waitForPresence(firstViewProductButton);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", viewBtn);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", viewBtn);

        return new ProductDetailPage(driver);
    }

    // TEST CASE 12
    public void hoverAndAddFirstProduct() {
        hoverAndClick(firstProduct, firstAddToCart);
        waitForVisibility(continueShoppingBtn, 5);
        click(continueShoppingBtn);
    }

    public void hoverAndAddSecondProductAndViewCart() {
        hoverAndClick(secondProduct, secondAddToCart);
        waitForVisibility(viewCartBtn, 5);
        click(viewCartBtn);
    }

    private void hoverAndClick(By product, By addBtn) {
        WebElement productElement = waitForPresence(product);
        WebElement addButton = waitForPresence(addBtn);

        Actions actions = new Actions(driver);

        // Hover over the product
        actions.moveToElement(productElement).pause(Duration.ofMillis(500)).perform();

        // Click the button using Actions to simulate real user click
        actions.moveToElement(addButton)
                .pause(Duration.ofMillis(200))
                .click()
                .perform();
    }
}
