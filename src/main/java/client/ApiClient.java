package client;

import config.ConfigManager;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiClient {

    private final String baseUri;

    public ApiClient() {
        this.baseUri = ConfigManager.get("base.url");
    }

    @Step("GET all products list")
    public Response getProductsList() {
        return given()
                .baseUri(baseUri)
                .when()
                .get(ApiEndpoints.PRODUCTS_LIST);
    }

    @Step("POST to products list endpoint")
    public Response postToProductsList() {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.JSON)
                .when()
                .post(ApiEndpoints.PRODUCTS_LIST);
    }

    @Step("GET all brands list")
    public Response getBrandsList() {
        return given()
                .baseUri(baseUri)
                .when()
                .get(ApiEndpoints.BRANDS_LIST);
    }

    @Step("PUT to brands list endpoint")
    public Response putToBrandsList() {
        return given()
                .baseUri(baseUri)
                .when()
                .put(ApiEndpoints.BRANDS_LIST);
    }

    @Step("Search products with term")
    public Response searchProduct(String searchTerm) {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.URLENC)
                .formParam("search_product", searchTerm)
                .when()
                .post(ApiEndpoints.SEARCH_PRODUCT);
    }

    @Step("Search products without search_product parameter")
    public Response searchProductWithoutParam() {
        return given()
                .baseUri(baseUri)
                .when()
                .post(ApiEndpoints.SEARCH_PRODUCT);
    }

    @Step("Verify login with email and password")
    public Response verifyLogin(String email, String password) {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.URLENC)
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .post(ApiEndpoints.VERIFY_LOGIN);
    }

    @Step("Verify login without email")
    public Response verifyLoginWithoutEmail(String password) {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.URLENC)
                .formParam("password", password)
                .when()
                .post(ApiEndpoints.VERIFY_LOGIN);
    }

    @Step("DELETE verify login endpoint")
    public Response deleteVerifyLogin() {
        return given()
                .baseUri(baseUri)
                .when()
                .delete(ApiEndpoints.VERIFY_LOGIN);
    }

    @Step("Update user account with provided data")
    public Response updateAccount(Map<String, String> userInfo) {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.URLENC)
                .formParams(userInfo)
                .when()
                .put(ApiEndpoints.UPDATE_ACCOUNT);
    }
}
