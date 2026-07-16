package tests;

import static io.restassured.RestAssured.*;

import base.baseTest;
import org.testng.annotations.Test;

public class getBookingId extends baseTest {
    @Test
    public void getId(){
        given()
                .contentType("application/json")
                .when()
                .get("/booking")
                .then()
                .statusCode(200);

    }
}
