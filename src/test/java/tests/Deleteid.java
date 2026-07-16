package tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import base.baseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class Deleteid extends baseTest {
    @Test
    public void createId() {
        //get the token
        String bodyPayload = "{\"username\": \"admin\", \"password\": \"password123\"}";

        Response authResponse = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body(bodyPayload)
                .when()
                .post("/auth");
        authResponse.then()
                .statusCode(200);
        String token = authResponse.jsonPath().getString("token");
        System.out.println("token" + token);
        String body = """
                {
                  "firstname": "Dolma",
                  "lastname": "Shrestha",
                  "totalprice": 6000,
                  "depositpaid": true,
                  "bookingdates": {
                    "checkin": "2025-06-16",
                    "checkout": "2025-06-17"
                  },
                  "additionalneeds": "Dinner,. Breakfast and bbq"
                }
                """;
        //create booking id
        Response responseId = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .header("Cookie","token=" + token)
                .contentType("application/json")
                .body(body)
                .when()
                .post("/booking");
        responseId.then().statusCode(200);
        responseId.then().body("booking.firstname", equalTo("Dolma"));
        responseId.then().body("booking.additionalneeds", containsString("bbq"));
        responseId.then().log().body();
        int idRes= responseId.jsonPath().getInt("bookingid");
        Response newRes= given()
                .header("Cookie","token=" + token)
                .when()
                .delete("/booking/" + idRes);
                newRes.then().statusCode(201);
                newRes.then().log().all();
                System.out.println("deleted succesfully");

    }
    }
