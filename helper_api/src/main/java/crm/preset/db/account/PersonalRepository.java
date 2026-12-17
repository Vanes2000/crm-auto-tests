package crm.preset.db.account;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;

public class PersonalRepository {

	private static final Logger log = LoggerFactory.getLogger(PersonalRepository.class);

	private final TransactionTemplate transactionTemplate;

	private final NamedParameterJdbcTemplate namedJdbc;

	public PersonalRepository(JdbcTemplate jdbcTemplate,TransactionTemplate transactionTemplate) {
		this.namedJdbc = new NamedParameterJdbcTemplate(jdbcTemplate);
		this.transactionTemplate = transactionTemplate;
	}

	private static final String DELETE_DOC_DATA = "DELETE FROM personal_doc_data pdd WHERE pdd.personal_id IN (:ids)";

	private static final String DELETE_DOC = "DELETE FROM personal_doc pd  WHERE pd.personal_id IN (:ids)";

	private static final String DELETE_ACCOUNT = "DELETE FROM personal_account pa WHERE pa.personal_id IN (:ids)";

	private static final String DELETE_LOG = "DELETE FROM personal_log pl WHERE pl.personal_id IN (:ids)";

	private static final String DELETE_DIRECTION = "DELETE FROM personal_direction pd WHERE pd.personal_id IN (:ids)";

	private static final String DELETE_PERSONAL = "DELETE FROM personal p WHERE p.id IN (:ids)";

	private static final String DELETE_TASK = "DELETE FROM task tk WHERE tk.from_account_id IN (:accountIds)";

	private void validateParam(List<Long> params, String name){
		if(params ==null){
			log.info("deleteDataPersonal: " + name + " пустой, удаление пропущено");
		}
	}

	public void deleteDataPersonal(List<Long> personalIds, List<Long> accountIds) {

		validateParam(personalIds,"personalIds");
		validateParam(accountIds, "accountIds");

		MapSqlParameterSource byIds = new MapSqlParameterSource("ids",personalIds);
		MapSqlParameterSource byAccountIds = new MapSqlParameterSource("accountIds",accountIds);

		transactionTemplate.executeWithoutResult(status -> {
			namedJdbc.update(DELETE_DOC_DATA,byIds);
			namedJdbc.update(DELETE_DOC,byIds);
			namedJdbc.update(DELETE_ACCOUNT,byIds);
			namedJdbc.update(DELETE_LOG,byIds);
			namedJdbc.update(DELETE_DIRECTION,byIds);
			namedJdbc.update(DELETE_PERSONAL,byIds);
			namedJdbc.update(DELETE_TASK,byAccountIds);

		});
	}

}