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
    private final AccountRepository accountRepository = new AccountRepository(dbConfig.jdbcTemplate(), dbConfig.transactionTemplate());
    private final AuthApiClient authApiClient = new AuthApiClient();
    private final PresetRegistry registry = new PresetRegistry();

    @BeforeSuite
    public void initRoot(ITestContext ctx) {

        try {

        System.out.println("Before START");
        final Faker faker = new Faker(new Locale("ru"));

        String username = "root_" + UUID.randomUUID().toString().substring(0, 8);
        String password = "root_" + UUID.randomUUID().toString().substring(0, 8);
        String fio = faker.name().fullName();
        String name = faker.name().firstName();

        long rootId = accountRepository.createRoot(username, password, fio, name);
        System.out.println("Root created");

        String rootToken = authApiClient.signIn(rootId, username, password);

        System.out.println("Root token created");

        AccountContext rootContext = AccountContext.root(rootId, rootToken);

        System.out.println("Context created");


        registry.setRootContext(rootContext);

        System.out.println("Root context set in registry");

        ctx.setAttribute("presetRegistry", registry);
        System.out.println("Registry set in ctx: " + (ctx.getAttribute("presetRegistry") != null));
        ctx.setAttribute("rootId", rootId);
        ctx.setAttribute("accountRepository", accountRepository);
        } catch (Exception e) {
            System.err.println("initRoot failed: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }

    }

    @AfterSuite(alwaysRun = true)
    public void cleanUp(ITestContext ctx) {
        try {
            Set<Long> ids = registry.getAllPresetIds();
            if (ids != null && !ids.isEmpty()) {
                System.out.println("Начинаем очистку пресетов. Всего ID: " + ids.size());
                for (Long id : ids) {
                    try {
                        accountRepository.cleanup(id);
                        System.out.println("Успешно удалён preset id=" + id);
                    } catch (Exception e) {
                        System.err.println("Ошибка при удалении preset id=" + id + ": " + e.getMessage());
                    }
                }
            }

            Object rootIdAttr = ctx.getAttribute("rootId");
            if (rootIdAttr != null) {
                long rootId = (long) rootIdAttr;
                try {
                    accountRepository.cleanup(rootId);
                    System.out.println("Успешно удалён rootId=" + rootId);
                } catch (Exception e) {
                    System.err.println("Ошибка при удалении rootId=" + rootId + ": " + e.getMessage());
                }
            }
        } finally {
            try {
                dbConfig.close();
                System.out.println("Пул соединений DbConfig закрыт");
            } catch (Exception e) {
                System.err.println("Ошибка при закрытии DbConfig: " + e.getMessage());
            }
        }
    }

}