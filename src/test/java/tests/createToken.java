package tests;

import static io.restassured.RestAssured.*;

import base.baseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class createToken extends baseTest {
    @Test
    public void getToken(){
        String bodyPayload= "{\"username\": \"admin\", \"password\": \"password123\"}";

        Response authResponse= given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body(bodyPayload)
                .when()
                .post("/auth");
                authResponse.then()
                .statusCode(200);
        String token= authResponse.jsonPath().getString("token");
        System.out.println("token" + token);

    }
}
