package crm.preset.db.account;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.Objects;

public class ScheduleRepository {

	private static final Logger log = LoggerFactory.getLogger(ScheduleRepository.class);

	private static final String DELETE_SCHEDULE = "DELETE FROM schedule s WHERE s.account_id=?";

	private final JdbcTemplate jdbcTemplate;

	private final TransactionTemplate transactionTemplate;

	public ScheduleRepository(JdbcTemplate jdbcTemplate,TransactionTemplate transactionTemplate) {
		this.jdbcTemplate = Objects.requireNonNull(jdbcTemplate,"jdbcTemplate не должен быть равным null");
		this.transactionTemplate = transactionTemplate;
	}

	public void deleteSchedule(long accountId) {
		if(accountId <= 0){
			log.info("deleteSchedule: accountId <= 0 ({}), удаление пропущено", accountId);
			return;
		}
		transactionTemplate.executeWithoutResult(status -> {
			jdbcTemplate.update(DELETE_SCHEDULE,accountId);
		});
	}

}
