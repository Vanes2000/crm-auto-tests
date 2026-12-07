package crm.preset.lifecycle;

import crm.preset.auth.AuthApiClient;
import crm.preset.config.DbConfig;
import crm.preset.db.account.AccountRepository;
import crm.preset.model.AccountContext;
import crm.preset.registry.PresetRegistry;
import net.datafaker.Faker;
import org.testng.ITestContext;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.util.Locale;
import java.util.Set;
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
		ctx.setAttribute("presetRegistry",registry);
		ctx.setAttribute("rootId",rootId);
	}

	@AfterSuite(alwaysRun = true)
	public void cleanUp(ITestContext ctx){
		Set<Long> ids = registry.getAllPresetIds();

		if(ids != null && ids.isEmpty()){
			System.out.println("Начинаем очистку пресетов. Всего ID: " + ids.size());
			for (Long id : ids) {
				try {
					accountRepository.cleanup(id);
					System.out.println("Успешно удалён preset id=" + id);
				}
				catch (Exception e) {}
			}
		}

	}

}
