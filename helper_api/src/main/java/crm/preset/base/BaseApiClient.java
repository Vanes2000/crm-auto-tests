package crm.preset.base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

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

	private void tokenValidation(String token){
		if (token == null || token.isBlank()) {
			throw new IllegalArgumentException("token не должен быть null");
		}
	}


	protected RequestSpecification authSpec(String token) {

		tokenValidation(token);

		return given()
				.spec(baseSpec())
				.auth().oauth2(token);
	}

	protected  RequestSpecification getPersonalSpec(String token) {

		tokenValidation(token);

		return given()
				.spec(baseSpec())
				.auth().oauth2(token);
	}

}