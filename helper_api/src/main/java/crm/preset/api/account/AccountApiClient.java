package crm.preset.api.account;

import crm.preset.api.account.dto.RequestBody;
import crm.preset.auth.AuthApiClient;
import crm.preset.auth.AuthClient;
import crm.preset.base.BaseApiClient;
import crm.preset.model.AccountContext;
import crm.preset.role.Role;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import jdk.jfr.RecordingState;
import net.datafaker.Faker;


public class AccountApiClient extends BaseApiClient {


	public Object createAccount(AccountContext accountContext,Role role,AuthClient authClient) {
//		restAssured().given()
//				.auth().oauth2(authClient.getToken())
//				.spec();


		return null;
	}


}
