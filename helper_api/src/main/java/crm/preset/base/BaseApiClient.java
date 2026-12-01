package crm.preset.base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseApiClient {

	private String urlCheck( ) {
		String baseUrl = System.getProperty("api.base_url");

		if (baseUrl == null || baseUrl.isBlank()) {
			throw new IllegalStateException("Системное свойство 'api.base_url' не задано");
		}
		return baseUrl;
	}

	protected RequestSpecification baseSpec( ) {
		return new RequestSpecBuilder()
				.setBaseUri(urlCheck())
				.setContentType(ContentType.JSON)
				.build();
	}

	protected RestAssured restAssured(){ return new RestAssured();}


}