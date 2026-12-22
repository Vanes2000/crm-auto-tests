package crm.preset.lifecycle;

import crm.preset.api.account.AccountApiClient;
import crm.preset.api.dto.RequestBodyFactory;
import crm.preset.api.schedule.CreateSchedule;
import crm.preset.auth.AuthApiClient;
import crm.preset.config.DbConfig;
import crm.preset.db.account.AccountRepository;
import crm.preset.generator.account.AccountPresetGenerator;
import crm.preset.model.AccountContext;
import crm.preset.model.AccountPreset;
import crm.preset.registry.PresetRegistry;
import crm.preset.role.Role;
import net.datafaker.Faker;
import org.testng.ITestContext;
import org.testng.annotations.BeforeSuite;

import java.util.Locale;
import java.util.UUID;

public class PresetLifecycle {

	private final DbConfig dbConfig = new DbConfig();
	private final AccountRepository accountRepository = new AccountRepository(dbConfig.jdbcTemplate(),dbConfig.transactionTemplate());
	private final AuthApiClient authApiClient = new AuthApiClient();
	private final PresetRegistry registry = new PresetRegistry();

	@BeforeSuite
	public void initRoot(ITestContext ctx) {

		final Faker faker = new Faker(new Locale("ru"));

		String username = "root_" + UUID.randomUUID().toString().substring(0,8);
		String password = "root_" + UUID.randomUUID().toString().substring(0,8);
		String fio = faker.name().fullName();
		String name = faker.name().firstName();

		long rootId = accountRepository.createRoot(username,password,fio,name);
		String rootToken = authApiClient.signIn(rootId,username,password);
		AccountContext rootContext = AccountContext.root(rootId,rootToken);
		registry.setRootContext(rootContext);

		AccountApiClient apiClient = new AccountApiClient();
		RequestBodyFactory factory = new RequestBodyFactory();
		AccountPresetGenerator generator = new AccountPresetGenerator(apiClient, registry, factory);
		AccountPreset obd = generator.generate(Role.OBD, rootContext);
		CreateSchedule createSchedule = new CreateSchedule();
		createSchedule.createSchedule(rootToken, obd.id());

		ctx.setAttribute("obd", obd.id());
		System.out.println(obd.id() + "ОБД создан и добавлен в контекст");
		ctx.setAttribute("presetRegistry",registry);
		ctx.setAttribute("rootId",rootId);
		ctx.setAttribute("accountRepository",accountRepository);
		ctx.setAttribute("dbConfig",dbConfig);

	}

}