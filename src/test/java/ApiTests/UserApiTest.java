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
        Response response = apiClient.verifyLogin(
                credentials.get("email"),
                credentials.get("password")
        );

        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(200))
                .body("message", equalTo("User exists!"));
        Allure.addAttachment("Email", credentials.get("email"));
        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }

    @Test(priority = 8, description = "API8-POST To Verify Login without email parameter")
    @Story("User Login Verification - Negative")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that login fails when email parameter is missing in the request")
    public void testVerifyLoginWithoutEmail() {
        Response response = apiClient.verifyLoginWithoutEmail("newuser789");
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(400))
                .body("message",
                        equalTo("Bad request, email or password parameter is missing in POST request."));

        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }

    @Test(priority = 9, description = "API9-DELETE To Verify Login")
    @Story("User Login Verification - Method Not Allowed")
    @Severity(SeverityLevel.MINOR)
    @Description("Verify that DELETE method is not supported for verify login endpoint")
    public void testDeleteVerifyLogin() {
        Response response = apiClient.deleteVerifyLogin();
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(405))
                .body("message", equalTo("This request method is not supported."));
        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }

    @Test(priority = 13, description = "API13-PUT METHOD To Update User Account")
    @Story("User Account Update")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that user account information can be updated successfully with valid data")
    public void testUpdateAccount() {
        Map<String, String> userInfo = UserInfo.getUpdateUserData();
        Response response = apiClient.updateAccount(userInfo);
        response.then()
                .log().body()
                .statusCode(200)
                .body("responseCode", equalTo(200))
                .body("message", equalTo("User updated!"));

        Allure.addAttachment("User Data", userInfo.toString());
        Allure.addAttachment("Response Body", "application/json",
                                    response.getBody().asString());
    }
}
