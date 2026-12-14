package crm.preset.api.personal;

import crm.preset.api.account.dto.RequestGetDataPersonal;
import crm.preset.base.BaseApiClient;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.Matchers.equalTo;


public class GetPersonal extends BaseApiClient {

	public List<Long> getAllIds(String token, RequestGetDataPersonal body) {

		JsonPath firstPage = fetchPage(token, body, 1);

		List<Long> allIds = new ArrayList<>(firstPage.getList("data.rows.id", Long.class));

		int totalPage = firstPage.getInt("data.totalPage");

		for (int page = 2; page <= totalPage; page++) {
			allIds.addAll(fetchPage(token, body, page).getList("data.rows.id", Long.class));
		}
		return allIds;
	}

	private JsonPath fetchPage(String token, RequestGetDataPersonal body, int page) {

		body.setCurrentPage(page);

		Response response = getPersonalSpec(token)
				.body(body)
				.when()
				.post("/pagination/v2/pay/table/personal_active")
				.then()
				.statusCode(200)
				.body("code", equalTo(1))
				.body("totalPage", equalTo(0))
				.extract()
				.response();


		return response.jsonPath();
	}

}
