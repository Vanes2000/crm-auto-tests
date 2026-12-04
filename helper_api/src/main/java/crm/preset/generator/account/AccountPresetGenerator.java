package crm.preset.generator.account;

import crm.preset.api.account.AccountApiClient;
import crm.preset.model.AccountContext;
import crm.preset.model.AccountPreset;
import crm.preset.registry.PresetRegistry;
import crm.preset.role.Role;
import net.datafaker.Faker;

import java.time.LocalDate;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AccountPresetGenerator {

	private static final ThreadLocal<Faker> FAKER = ThreadLocal.withInitial(() -> new Faker(new Locale("ru")));

	private static final AtomicLong COUNTER = new AtomicLong(0);

	private final AccountApiClient api;
	private final PresetRegistry registry;

	public AccountPresetGenerator(AccountApiClient api, PresetRegistry registry) {

		this.api = api;
		this.registry = registry;
	}

	private static Faker faker() {
		return FAKER.get();
	}

	private void validateNotNull(String value){
		if(value == null){
			throw new IllegalArgumentException("Не должен быть null");
		}

	}

	public AccountPreset generate(Role role, AccountContext context){

		String uniqueSuffix = UUID.randomUUID().toString().substring(0, 8);

		validateNotNull(String.valueOf(role));
		validateNotNull(String.valueOf(context));

		String suffix = "_" + UUID.randomUUID();


		String fio = faker().name().nameWithMiddle() + suffix;
		String name = faker().name().lastName() + suffix;
		String username = faker().credentials().username() + suffix;
		String password = faker().credentials().password(8, 20, true, true, true) + suffix;
		String email = "test" + uniqueSuffix + "@mail.ru";
		String telefon = faker().numerify("+79#########");
		LocalDate birthday = faker().timeAndDate().birthday(18, 65);

		Role.DBA.getObjectType();
		Role.DBA.isChief();
		Role.DBA.getColor();
		Role.DBA.getDirectionJson();
		Role.DBA.getOfficeId();
		Role.DBA.getPermissionId();
		long chiefId = context.id();


	}
}
