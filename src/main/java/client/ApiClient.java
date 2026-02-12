package client;

import config.ConfigManager;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiClient {

    private final String baseUri;

    // Constructor to get base URL from config
    public ApiClient() {
        this.baseUri = ConfigManager.get("base.url");
    }

    public Response getProductsList() {
        return given()
                .baseUri(baseUri)
                .when()
                .get(ApiEndpoints.PRODUCTS_LIST);
    }

    public Response postToProductsList() {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.JSON)
                .when()
                .post(ApiEndpoints.PRODUCTS_LIST);
    }

    public Response getBrandsList() {
        return given()
                .baseUri(baseUri)
                .when()
                .get(ApiEndpoints.BRANDS_LIST);
    }

    public Response putToBrandsList() {
        return given()
                .baseUri(baseUri)
                .when()
                .put(ApiEndpoints.BRANDS_LIST);
    }

    public Response searchProduct(String searchTerm) {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.URLENC)
                .formParam("search_product", searchTerm)
                .when()
                .post(ApiEndpoints.SEARCH_PRODUCT);
    }

    public Response searchProductWithoutParam() {
        return given()
                .baseUri(baseUri)
                .when()
                .post(ApiEndpoints.SEARCH_PRODUCT);
    }

    public Response verifyLogin(String email, String password) {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.URLENC)
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .post(ApiEndpoints.VERIFY_LOGIN);
    }

    public Response verifyLoginWithoutEmail(String password) {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.URLENC)
                .formParam("password", password)
                .when()
                .post(ApiEndpoints.VERIFY_LOGIN);
    }

    public Response deleteVerifyLogin() {
        return given()
                .baseUri(baseUri)
                .when()
                .delete(ApiEndpoints.VERIFY_LOGIN);
    }

    public Response updateAccount(Map<String, String> userInfo) {
        return given()
                .baseUri(baseUri)
                .contentType(ContentType.URLENC)
                .formParams(userInfo)
                .when()
                .put(ApiEndpoints.UPDATE_ACCOUNT);
    }
}