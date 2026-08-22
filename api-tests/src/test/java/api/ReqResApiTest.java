package api;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ReqResApiTest {

    @Test
    void getUsers_shouldReturnUsersSuccessfully() {

        given()
            .header("x-api-key", "YOUR_API_KEY")
            .queryParam("page", 2)

        .when()
            .get("https://reqres.in/api/users")

        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .body("data", not(empty()))
            .body("data[0].id", notNullValue())
            .body("data[0].email", notNullValue());
    }
}