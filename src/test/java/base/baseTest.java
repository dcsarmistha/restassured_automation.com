package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public class baseTest {
    @BeforeMethod
    public void setUp(){
        RestAssured.baseURI= "https://restful-booker.herokuapp.com";
    }
}
