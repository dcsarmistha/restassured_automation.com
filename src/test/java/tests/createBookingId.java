package tests;

import static io.restassured.RestAssured.*;

import base.baseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class createBookingId extends baseTest {
@Test
    public void createId(){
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
    String body = """
{
  "firstname": "suresh",
  "lastname": "dc",
  "totalprice": 10000,
  "depositpaid": true,
  "bookingdates": {
    "checkin": "2025-06-16",
    "checkout": "2025-06-17"
  },
  "additionalneeds": "Breakfast and dinner"
}
""";
    Response responseId= given()
            .header("Authorization", "Bearer" + token)
            .contentType("application/json")
            .body(body)
            .when()
            .post("/booking");
            responseId.then().statusCode(200);
            responseId.then().log().body();



}
}
