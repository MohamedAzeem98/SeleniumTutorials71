package api.client;

import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class OrderApi {
	public static String createOrder(String token) {

        Response response =
            given()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body("{\"productId\": \"APPLE_MAC\"}")
            .when()
                .post("/orders")
            .then()
                .statusCode(201)
                .extract().response();

        return response.jsonPath().getString("orderId");
    }
	}
