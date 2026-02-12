package base;

import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://automationexercise.com";
        RestAssured.registerParser("text/html", Parser.JSON);
    }
}