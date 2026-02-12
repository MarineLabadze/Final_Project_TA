package ApiTests;

import base.BaseTest;
import client.ApiClient;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

@Epic("Product Management APIs")
@Feature("Product and Brand Operations")
public class ProductsApiTest extends BaseTest {

    private ApiClient apiClient;

    @BeforeClass
    public void setupTest() {
        apiClient = new ApiClient();
    }

    @Test(priority = 1, description = "API1-Get All Products List")
    @Story("Product Listing")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that all products can be retrieved successfully via GET request")
    public void testGetProductsList() {
        Response response = apiClient.getProductsList();
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(200))
                .body("products.size()", greaterThan(0));
        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }

    @Test(priority = 2, description = "API2-POST To All Products List")
    @Story("Product Listing - Method Not Allowed")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that POST method is not supported for products list endpoint")
    public void testPostToProductsList() {
        Response response = apiClient.postToProductsList();
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(405))
                .body("message", equalTo("This request method is not supported."));

        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }

    @Test(priority = 3, description = "API3-Get All Brands List")
    @Story("Brand Listing")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that all brands can be retrieved successfully via GET request")
    public void testGetBrandsList() {
        Response response = apiClient.getBrandsList();
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(200))
                .body("brands.size()", greaterThan(0));
        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }

    @Test(priority = 4, description = "API4-PUT To All Brands List")
    @Story("Brand Listing - Method Not Allowed")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that PUT method is not supported for brands list endpoint")
    public void testPutToBrandsList() {
        Response response = apiClient.putToBrandsList();
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(405))
                .body("message", equalTo("This request method is not supported."));
        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }

    @Test(priority = 5, description = "API5-POST To Search Product")
    @Story("Product Search")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that products can be searched using search_product parameter")
    public void testSearchProduct() {
        String searchTerm = "top";
        Response response = apiClient.searchProduct(searchTerm);
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(200))
                .body("products", notNullValue());
        Allure.addAttachment("Search Term", searchTerm);
        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }

    @Test(priority = 6, description = "API6-POST To Search Product without search_product parameter")
    @Story("Product Search - Negative")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that search fails when search_product parameter is missing")
    public void testSearchProductWithoutParameter() {
        Response response = apiClient.searchProductWithoutParam();
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(400))
                .body("message",
                        equalTo("Bad request, search_product parameter is missing in POST request."));
        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }
}
