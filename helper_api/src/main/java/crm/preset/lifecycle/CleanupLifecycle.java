package crm.preset.lifecycle;

import crm.preset.api.dto.RequestGetDataPersonal;
import crm.preset.api.personal.GetPersonal;
import crm.preset.auth.AuthApiClient;
import crm.preset.config.DbConfig;
import crm.preset.db.account.AccountRepository;
import crm.preset.db.account.PersonalRepository;
import crm.preset.db.account.ScheduleRepository;
import crm.preset.model.AccountPreset;
import crm.preset.registry.PresetRegistry;
import crm.preset.role.Role;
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

		PresetRegistry registry = (PresetRegistry) ctx.getAttribute("presetRegistry");
		if (registry == null) {
			log.error("registry не найден в ITestContext — cleanup пропущен");
			return;
		}

		AccountRepository accountRepository = (AccountRepository) ctx.getAttribute("accountRepository");
		if (accountRepository == null) {
			log.error("accountRepository не найден в ITestContext — cleanup пропущен");
			return;
		}

		try {
			AuthApiClient authApiClient = new AuthApiClient();
			PersonalRepository personalRepository = new PersonalRepository(dbConfig.jdbcTemplate(), dbConfig.transactionTemplate());
			ScheduleRepository scheduleRepository = new ScheduleRepository(dbConfig.jdbcTemplate(), dbConfig.transactionTemplate());

			GetPersonal getPersonal = new GetPersonal();

			for (Long accountId : registry.getAllPresetIds()) {
				try {
					AccountPreset preset = registry.getPreset(accountId);
					if (preset == null) {
						log.error("Пресет accountId={} не найден в registry — пропуск", accountId);
						continue;
					}

					if(preset.role() == Role.OBD){
						scheduleRepository.deleteSchedule(accountId);
						accountRepository.cleanup(accountId);
					}
					else {
						String token = authApiClient.signIn(accountId, preset.login(), preset.password());
						List<Long> personalIds = getPersonal.getAllIds(token, new RequestGetDataPersonal());
						System.out.println("Получены данные линейщиков " + personalIds);
						personalRepository.deleteDataPersonal(personalIds, List.of(accountId));
						System.out.println("Персонал успешно удалён " + personalIds);
						accountRepository.cleanup(accountId);
						System.out.println("Аккаунты успешно удалены " + accountId);
					}

				} catch (Exception e) {
					log.error("Ошибка при очистке пресета accountId={}: {}", accountId, e.getMessage(), e);
				}
			}

			Object rootIdAttr = ctx.getAttribute("rootId");
			if (rootIdAttr == null) {
				log.error("rootId не найден в ITestContext — удаление root пропущено");
			} else {
				long rootId = (long) rootIdAttr;
				if (rootId <= 0) {
					log.error("rootId должен быть больше 0, получено: {}", rootId);
				} else {
					try {
						accountRepository.cleanup(rootId);
					} catch (Exception e) {
						log.error("Не удалось удалить root (rootId={}) в cleanup: {}", rootId, e.getMessage(), e);
					}
				}
			}
		} finally {
			try {
				dbConfig.close();
			} catch (Exception e) {
				log.error("Ошибка при закрытии DbConfig: {}", e.getMessage(), e);
			}
		}
	}
}