package crm.preset.api.personal;

import crm.preset.base.BaseApiClient;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.equalTo;

public class GetPersonal extends BaseApiClient {

	public GetPersonal(String token) {

		Response response = authSpec(token)
				.when()
				.get("/pagination/v2/pay/table/personal_active")
				.then()
				.statusCode(200)
				.body("code",equalTo(1))
				.extract()
				.response();

		JsonPath jsonPath = response.jsonPath();

		int personalId = jsonPath.getInt("id");

	}

}
