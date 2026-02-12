package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailPage extends BasePage {

    private By productName = By.xpath("//div[@class='product-information']/h2");
    private By category = By.xpath("//div[@class='product-information']/p[contains(text(),'Category')]");
    private By price = By.xpath("//div[@class='product-information']//span[starts-with(text(),'Rs.')]");
//    private By quantityInput = By.xpath("//div[@class='product-information']//input[@id='quantity']");
//    private By addToCartButton = By.xpath("//div[@class='product-information']//button[contains(@class,'cart')]");
    private By availability = By.xpath("//div[@class='product-information']/p[b[text()='Availability:']]");
    private By condition = By.xpath("//div[@class='product-information']/p[b[text()='Condition:']]");
    private By brand = By.xpath("//div[@class='product-information']/p[b[text()='Brand:']]");



    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductNameVisible() {
        return isVisible(productName);
    }

    public boolean isProductCategoryVisible() {
        return isVisible(category);
    }

    public boolean isProductPriceVisible() {
        return isVisible(price);
    }

    public boolean isProductAvailabilityVisible() {
        return isVisible(availability);
    }

    public boolean isProductConditionVisible() {
        return isVisible(condition);
    }

    public boolean isProductBrandVisible() {
        return isVisible(brand);
    }
}
