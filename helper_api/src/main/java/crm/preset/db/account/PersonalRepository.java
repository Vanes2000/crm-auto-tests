package crm.preset.db.account;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.Objects;

public class PersonalRepository {

	private final JdbcTemplate jdbcTemplate;

	private final TransactionTemplate transactionTemplate;

	public PersonalRepository(JdbcTemplate jdbcTemplate,TransactionTemplate transactionTemplate) {
		this.jdbcTemplate = Objects.requireNonNull(jdbcTemplate,"jdbcTemplate не должен быть равным null");
		this.transactionTemplate = transactionTemplate;
	}

	private static final String DELETE_DOC_DATA = "DELETE FROM personal_doc_data pdd WHERE pdd.personal_id = ?";

	private static final String DELETE_DOC = "DELETE FROM personal_doc pd  WHERE pd.personal_id = ?";

	private static final String DELETE_ACCOUNT = "DELETE FROM personal_account pa WHERE pa.account_id = ?";

	private static final String DELETE_LOG = "DELETE FROM personal_log pl WHERE pl.account_id = ?";

	private static final String DELETE_DIRECTION = "DELETE FROM personal_direction pd WHERE pd.personal_id = ?";

	private static final String DELETE_PERSONAL = "DELETE FROM personal p WHERE p.account_id = ?";


	private static void validateId(long id, String name) {
		if (id <= 0) {
			throw new IllegalArgumentException(name + " должен быть больше нуля");
		}
	}

	public void deleteDataPersonal(long accountId,long personalId) {
		validateId(personalId, "personal_id");
		validateId(accountId, "account_id");

		transactionTemplate.executeWithoutResult(status -> {
			jdbcTemplate.update(DELETE_PERSONAL,accountId);
			jdbcTemplate.update(DELETE_DOC_DATA,personalId);
			jdbcTemplate.update(DELETE_DOC,personalId);
			jdbcTemplate.update(DELETE_ACCOUNT,accountId);
			jdbcTemplate.update(DELETE_LOG,accountId);
			jdbcTemplate.update(DELETE_DIRECTION,personalId);
		});
	}

}
