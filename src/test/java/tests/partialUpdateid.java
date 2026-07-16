package tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import base.baseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class partialUpdateid extends baseTest {
    @Test
    public void patchId(){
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

        String bodyPatch= "{\"firstname\": \"Sarmi\", \"lastname\": \"Dangi\"}";
        Response bodyResponse= given()
                .header("Cookie", "token=" + token)
                .contentType("application/json")
                .body(bodyPatch)
                .when()
                .patch("/booking/1");
        bodyResponse.then().statusCode(200);
        bodyResponse.then().body("firstname", equalTo("Sarmi"));
        bodyResponse.then().log().all();


    }
}
