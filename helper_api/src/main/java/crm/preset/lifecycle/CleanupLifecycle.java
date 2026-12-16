package crm.preset.lifecycle;

import crm.preset.api.account.dto.RequestGetDataPersonal;
import crm.preset.api.personal.GetPersonal;
import crm.preset.auth.AuthApiClient;
import crm.preset.config.DbConfig;
import crm.preset.db.account.AccountRepository;
import crm.preset.db.account.PersonalRepository;
import crm.preset.model.AccountPreset;
import crm.preset.registry.PresetRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.annotations.AfterSuite;

import java.util.List;

public class CleanupLifecycle {

    private static final Logger log = LoggerFactory.getLogger(CleanupLifecycle.class);

    @AfterSuite(alwaysRun = true)
    public void cleanup(ITestContext ctx) {
        DbConfig dbConfig = (DbConfig) ctx.getAttribute("dbConfig");
        if (dbConfig == null) {
            log.error("dbConfig не найден в ITestContext — cleanup пропущен");
            return;
        }

        AuthApiClient authApiClient = new AuthApiClient();

        PersonalRepository personalRepository = new PersonalRepository(dbConfig.jdbcTemplate(), dbConfig.transactionTemplate());

        GetPersonal getPersonal = new GetPersonal();

        PresetRegistry registry = (PresetRegistry) ctx.getAttribute("presetRegistry");

        if (registry == null) {
            log.error("registry не найден в ITestContext — cleanup пропущен");
            return;
        }

        AccountRepository accountRepository = (AccountRepository) ctx.getAttribute("accountRepository");

        if (accountRepository == null) {
            log.error("dbConfig не найден в ITestContext — cleanup пропущен");
            return;
        }

        long rootId = (long) ctx.getAttribute("rootId");

        if (rootId <= 0) {
            throw new IllegalStateException("Root должен быть больше нуля");
        }

        for (Long accountId : registry.getAllPresetIds()) {
            try {
                AccountPreset preset = registry.getPreset(accountId);

                String token = authApiClient.signIn(accountId, preset.login(), preset.password());

                List<Long> personalIds = getPersonal.getAllIds(token, new RequestGetDataPersonal());

                personalRepository.deleteDataPersonal(personalIds);
                accountRepository.cleanup(accountId);

            } catch (Exception e) {
                log.error("Ошибка при очистке пресета personalId={}: {}", accountId, e.getMessage(), e);
            }
        }

            try {
                accountRepository.cleanup(rootId);
            } catch (Exception e) {
                log.error("Ошибка при удалении rootId={}: {}", rootId, e.getMessage(), e);
            } finally {
                try {
                    dbConfig.close();
                } catch (Exception e) {
                    log.error("Ошибка при закрытии DbConfig: {}", e.getMessage(), e);
                }
            }
        }
    }
}
