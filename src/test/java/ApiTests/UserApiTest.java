package ApiTests;

import base.BaseTest;
import client.ApiClient;
import io.qameta.allure.*;
import io.restassured.response.Response;
import model.UserInfo;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.Map;
import static org.hamcrest.Matchers.equalTo;

@Epic("User Management APIs")
@Feature("User Authentication and Account Management")
public class UserApiTest extends BaseTest {

    private ApiClient apiClient;

    @BeforeClass
    public void setupTest() {
        apiClient = new ApiClient();
    }

    @Test(priority = 7, description = "API7-POST To Verify Login with valid details")
    @Story("User Login Verification")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that a registered user can successfully login with valid email and password")
    public void testVerifyLoginValid() {
        Map<String, String> credentials = UserInfo.getValidLoginCredentials();

        Allure.step("Retrieve valid user credentials", () -> {
            Allure.addAttachment("Email", credentials.get("email"));
        });

        Allure.step("Send POST request to verify login", () -> {
            Response response = apiClient.verifyLogin(
                    credentials.get("email"),
                    credentials.get("password")
            );

            Allure.step("Verify successful login response", () -> {
                response.then()
                        .log().body()
                        .statusCode(200)
                        .body("responseCode", equalTo(200))
                        .body("message", equalTo("User exists!"));
            });

            Allure.addAttachment("Response Body", "application/json", response.getBody().asString());
        });
    }

    @Test(priority = 8, description = "API8-POST To Verify Login without email parameter")
    @Story("User Login Verification - Negative")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that login fails when email parameter is missing in the request")
    public void testVerifyLoginWithoutEmail() {
        Allure.step("Send POST request with password only (missing email)", () -> {
            Response response = apiClient.verifyLoginWithoutEmail("newuser789");

            Allure.step("Verify bad request error response", () -> {
                response.then()
                        .log().body()
                        .statusCode(200)
                        .body("responseCode", equalTo(400))
                        .body("message", equalTo("Bad request, email or password parameter is missing in POST request."));
            });

            Allure.addAttachment("Response Body", "application/json", response.getBody().asString());
        });
    }

    @Test(priority = 9, description = "API9-DELETE To Verify Login")
    @Story("User Login Verification - Method Not Allowed")
    @Severity(SeverityLevel.MINOR)
    @Description("Verify that DELETE method is not supported for verify login endpoint")
    public void testDeleteVerifyLogin() {
        Allure.step("Send DELETE request to verify login endpoint", () -> {
            Response response = apiClient.deleteVerifyLogin();

            Allure.step("Verify method not supported error response", () -> {
                response.then()
                        .log().body()
                        .statusCode(200)
                        .body("responseCode", equalTo(405))
                        .body("message", equalTo("This request method is not supported."));
            });

            Allure.addAttachment("Response Body", "application/json", response.getBody().asString());
        });
    }

    @Test(priority = 13, description = "API13-PUT METHOD To Update User Account")
    @Story("User Account Update")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that user account information can be updated successfully with valid data")
    public void testUpdateAccount() {
        Map<String, String> userInfo = UserInfo.getUpdateUserData();

        Allure.step("Prepare user update data", () -> {
            Allure.addAttachment("User Data", userInfo.toString());
        });

        Allure.step("Send PUT request to update account", () -> {
            Response response = apiClient.updateAccount(userInfo);

            Allure.step("Verify account updated successfully", () -> {
                response.then()
                        .log().body()
                        .statusCode(200)
                        .body("responseCode", equalTo(200))
                        .body("message", equalTo("User updated!"));
            });

            Allure.addAttachment("Response Body", "application/json", response.getBody().asString());
        });
    }
}