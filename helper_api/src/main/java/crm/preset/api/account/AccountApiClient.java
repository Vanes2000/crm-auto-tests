package crm.preset.api.account;

import crm.preset.api.account.dto.AccountCredentials;
import crm.preset.api.account.dto.RequestBody;

import crm.preset.base.BaseApiClient;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;


public class AccountApiClient extends BaseApiClient {

	public long createAccount(String token,RequestBody body) {

		if (body == null) {
			throw new IllegalArgumentException("body не должен быть null");
		}

		long id = authSpec(token)
				.body(body)
				.when()
				.post("/set/account")
				.then()
				.statusCode(200)
				.body("code",equalTo(1))
				.body("id",notNullValue())
				.extract()
				.jsonPath()
				.getLong("id");

		if (id <= 0) {
			throw new IllegalArgumentException("id созданного аккаунта должен быть больше 0, получено " + id);
		}

		return id;
	}

	public AccountCredentials getAccount(long id,String token) {

		Response response = authSpec(token)
				.when()
				.get("/get/form/account/" + id)
				.then()
				.statusCode(200)
				.body("code",equalTo(1))
				.extract()
				.response();

		JsonPath jsonPath = response.jsonPath();

		String username = jsonPath.getString("data.username");
		String password = jsonPath.getString("data.password");


		return new AccountCredentials(username,password);
	}

}