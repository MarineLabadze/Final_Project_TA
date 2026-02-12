package model;
import java.util.HashMap;
import java.util.Map;

public class UserInfo {
    public static Map<String, String> getValidLoginCredentials() {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("email", "newuser789@gmail.com");
        credentials.put("password", "newuser789");
        return credentials;
    }

    public static Map<String, String> getUpdateUserData() {
        Map<String, String> userInfo = new HashMap<>();
        userInfo.put("name", "user");
        userInfo.put("email", "newuser789@gmail.com");
        userInfo.put("password", "newuser789");
        userInfo.put("title", "Mr");
        userInfo.put("birth_date", "12");
        userInfo.put("birth_month", "May");
        userInfo.put("birth_year", "2000");
        userInfo.put("firstname", "Test");
        userInfo.put("lastname", "User");
        userInfo.put("company", "Test Company");
        userInfo.put("address1", "1 test St");
        userInfo.put("address2", "12 TA St");
        userInfo.put("country", "Canada");
        userInfo.put("zipcode", "123456");
        userInfo.put("state", "Ontario");
        userInfo.put("city", "Toronto");
        userInfo.put("mobile_number", "9876543210");
        return userInfo;
    }
}

