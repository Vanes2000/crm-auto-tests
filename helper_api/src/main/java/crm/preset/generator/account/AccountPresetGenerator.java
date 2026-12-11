package crm.preset.generator.account;

import crm.preset.api.account.AccountApiClient;
import crm.preset.api.account.dto.AccountCredentials;
import crm.preset.api.account.dto.RequestBody;
import crm.preset.api.account.dto.RequestBodyFactory;
import crm.preset.model.AccountContext;
import crm.preset.model.AccountPreset;
import crm.preset.registry.PresetRegistry;
import crm.preset.role.Role;

import java.util.Objects;


public class AccountPresetGenerator {

	private final AccountApiClient accountApiClient;
	private final PresetRegistry registry;
	private final RequestBodyFactory requestBodyFactory;

	public AccountPresetGenerator(AccountApiClient api,PresetRegistry registry,RequestBodyFactory bodyFactory) {
		this.accountApiClient = Objects.requireNonNull(api,"api не должен быть null");
		this.registry = Objects.requireNonNull(registry,"registry не должен быть null");
		this.requestBodyFactory = Objects.requireNonNull(bodyFactory,"bodyFactory не должен быть null");
	}

	public AccountPreset generate(Role role,AccountContext context) {

		if (role == null) {
			throw new IllegalArgumentException("role must not be null");
		}
		if (context == null) {
			throw new IllegalArgumentException("context must not be null");
		}

		RequestBody body = requestBodyFactory.create(role,context);

		System.out.println("=== Request body ===");
		System.out.println(body);

		long id = accountApiClient.createAccount(context.token(),body);

		System.out.println("=== Create account ===");
		System.out.println(id);

		AccountCredentials credentials = accountApiClient.getAccount(id,context.token());

		AccountPreset preset = new AccountPreset(id,credentials.username(),credentials.password(),role,context);

		registry.register(preset);


		return preset;
	}

}
