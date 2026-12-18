package crm.preset.api.personal;

import crm.preset.api.account.dto.RequestGetDataPersonal;
import crm.preset.base.BaseApiClient;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.Matchers.equalTo;


public class GetPersonal extends BaseApiClient {

	public List<Long> getAllIds(String token,RequestGetDataPersonal body) {

		JsonPath firstPage = fetchPage(token,body,1);

		List<Long> allIds = new ArrayList<>(firstPage.getList("data.rows.id",Long.class));

		int totalPage = firstPage.getInt("data.totalPage");
		if (totalPage == 0) {
			System.out.println("Запрос не вернул данные сотрудников: totalPage=0");
			return List.of();
		}

		for (int page = 2; page <= totalPage; page++) {
			allIds.addAll(fetchPage(token,body,page).getList("data.rows.id",Long.class));
		}

		return allIds;
	}

	private RequestGetDataPersonal copyWithPage(RequestGetDataPersonal source, int page) {
		RequestGetDataPersonal copy = new RequestGetDataPersonal();
		copy.setSearchGlobal(source.getSearchGlobal());
		copy.setSearchColumns(source.getSearchColumns());
		copy.setCountRows(source.getCountRows());
		copy.setFilters(source.getFilters());
		copy.setSorts(source.getSorts());
		copy.setCurrentPage(page);
		return copy;
	}

	private JsonPath fetchPage(String token,RequestGetDataPersonal body,int page) {

		RequestGetDataPersonal pageBody = copyWithPage(body, page);

		Response response = authSpec(token)
				.body(pageBody)
				.when()
				.post("/pagination/v2/pay/table/personal_active")
				.then()
				.statusCode(200)
				.body("code",equalTo(1))
				.extract()
				.response();

		System.out.println(response.getBody().prettyPrint());

		return response.jsonPath();
	}

}
