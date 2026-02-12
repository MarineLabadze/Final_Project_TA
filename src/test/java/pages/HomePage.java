package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By signupLoginButton = By.xpath("//a[text()=' Signup / Login']");
    private By logoutButton = By.xpath("//a[@href='/logout']");
    private By productsButton=By.xpath("//a[text()=' Products']");
    private By homeSlider = By.id("slider");
    private By subscriptionTitle = By.xpath("//h2[text()='Subscription']");
    private By subscriptionEmailInput = By.id("susbscribe_email");
    private By subscribeButton = By.id("subscribe");
    private By successMessage =
            By.xpath("//div[contains(@class,'alert-success') and contains(text(),'successfully subscribed')]");
    private By categoryList = By.id("accordian");
    private By womanCategory = By.xpath("//div[@id='accordian']//a[@href='#Women']");
    private By menCategory = By.xpath("//div[@id='accordian']//a[@href='#Men']");
    private By topSubcategory = By.xpath("//div[@id='Women']//a[normalize-space(text())='Tops']");
    private By jeansSubcategory = By.xpath("//div[@id='Men']//a[normalize-space(text())='Jeans']");

    private By TopCategoryText = By.xpath("//h2[text()='Women - Tops Products']");
    private By jeansCategoryText = By.xpath("//h2[text()='Men - Jeans Products']");



    public HomePage(WebDriver driver) {
        super(driver);
    }


    public RegistrationPage goToRegistration() {
        click(signupLoginButton);
        return new RegistrationPage(driver);
    }

    public LoginPage goToLogin() {
        click(signupLoginButton);
        return new LoginPage(driver);
    }

    public HomePage clickLogout() {
        click(logoutButton);
        return this;
    }
    public HomePage clickProductsButton(){
        click(productsButton);
        return this;
    }

    public boolean isHomePageVisible() {
        return isVisible(homeSlider);
    }

    public void scrollToFooter() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    public boolean isSubscriptionTitleVisible() {
        return isVisible(subscriptionTitle);
    }

    public void subscribeWithEmail(String email) {
        type(subscriptionEmailInput, email);
        click(subscribeButton);
    }

    public boolean isSubscriptionSuccessMessageVisible() {
        return waitForVisibility(successMessage, 5);
    }


    //TEST CASE 18

    public boolean isCategorySidebarVisible(){
        return isVisible(categoryList);
    }
    public HomePage clickWomenCategory(){
        clickJS(womanCategory);       // expand
        clickJS(topSubcategory);      // click subcategory
        return this;
    }

    public boolean isTopCategoryTextVisible(){
        return isVisible(TopCategoryText);
    }

    public HomePage clickMenCategory(){
        clickJS(menCategory);
        clickJS(jeansSubcategory);
        return this;
    }

    public boolean isJeansCategoryTextVisible(){
        return isVisible(jeansCategoryText);
    }




}
