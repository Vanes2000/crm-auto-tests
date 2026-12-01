package crm.preset.api.account;

import crm.preset.api.account.dto.RequestBody;

import crm.preset.base.BaseApiClient;
import io.restassured.RestAssured;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;


public class AccountApiClient extends BaseApiClient {


    public long createAccount(String token, RequestBody body) {

        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("token не должен быть null");
        }

        if (body == null) {
            throw new IllegalArgumentException("body не должен быть null");
        }

        long id = RestAssured.given()
                .spec(baseSpec())
                .body(body)
                .auth().oauth2(token)
                .when()
                .post("/set/account")
                .then()
                .statusCode(200)
                .body("code", equalTo(1))
                .body("id", notNullValue())
                .extract()
                .jsonPath()
                .getLong("id");

        return id;
    }

}
