package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage {

    private By cartRows = By.cssSelector("tr[id^='product-']");
    private By firstProductPrice = By.xpath("(//td[@class='cart_price']/p)[1]");
    private By secondProductPrice = By.xpath("(//td[@class='cart_price']/p)[2]");
    private By firstQuantity = By.xpath("(//button[@class='disabled'])[1]");
    private By secondQuantity = By.xpath("(//button[@class='disabled'])[2]");
    private By firstTotal = By.xpath("(//p[@class='cart_total_price'])[1]");
    private By secondTotal = By.xpath("(//p[@class='cart_total_price'])[2]");
    private By firstCartRow = By.xpath("(//tr[starts-with(@id,'product-')])[1]");


    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean areTwoProductsInCart() {
        return driver.findElements(cartRows).size() == 2;
    }

    public boolean isPriceVisible() {
        return isVisible(firstProductPrice) && isVisible(secondProductPrice);
    }

    public boolean isQuantityVisible() {
        return isVisible(firstQuantity) && isVisible(secondQuantity);
    }

    public boolean isTotalVisible() {
        return isVisible(firstTotal) && isVisible(secondTotal);
    }


    // TEST CASE 17
    public String getFirstProductId() {
        return driver.findElement(firstCartRow).getAttribute("id");
    }

    public void removeProductById(String productId) {
        By removeBtn = By.xpath("//tr[@id='" + productId + "']//a[contains(@class,'cart_quantity_delete')]");
        click(removeBtn);
        By row = By.id(productId);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(row));
    }
    public boolean isProductRemovedById(String productId) {
        return driver.findElements(By.id(productId)).isEmpty();
    }


}

