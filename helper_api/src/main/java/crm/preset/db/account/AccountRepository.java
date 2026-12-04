package crm.preset.db.account;

import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.transaction.support.TransactionTemplate;

import java.sql.*;
import java.time.LocalDate;
import java.util.Objects;


public class AccountRepository {

	private final JdbcTemplate jdbcTemplate;

	private final TransactionTemplate transactionTemplate;


	public AccountRepository(JdbcTemplate jdbcTemplate,TransactionTemplate transactionTemplate) {
		this.jdbcTemplate = Objects.requireNonNull(jdbcTemplate,"jdbcTemplate не должен быть равным null");
		this.transactionTemplate = transactionTemplate;
	}

	private static void validateAccountId(long accountId) {
		if (accountId <= 0) {
			throw new IllegalArgumentException("accountId должен быть больше 0, получено: " + accountId);
		}
	}

	private static void validateNotBlank(String value) {
		if(value == null ||value.isBlank()){
			throw new IllegalArgumentException("root не должен быть пустым или null");
		}
	}

	private static final String INSERT_ACCOUNT = "INSERT INTO sys_account (" +
			"username,name,fio," +
			"password,birthday,email," +
			"telefon,comment,permission_id," +
			"object_json,direction_json,object_types," +
			"disabled,del,color," +
			"chief_id,is_chief,chat_id," +
			"viewer_id,bot_action,bot_action_step,bot_cancel," +
			"landline_phone,is_personal_vertical,office_id) VALUES" +
			"(?,?,?," +
			"?,?,?," +
			"?,?,?," +
			"?,?,?," +
			"?,?,?," +
			"?,?,?," +
			"?,?,?," +
			"?,?,?,?);";

	private static final String INSERT_DIRECTION = "INSERT INTO account_directions (" +
			"account_id,direction_id) VALUES" +
			"(?,?);";

	private static final String INSERT_TYPE = "INSERT INTO account_types (" +
			"account_id,type_id) VALUES" +
			"(?,?);";

	private static final String DELETE_ACCOUNT = "DELETE FROM sys_account WHERE id = ?;";
	private static final String DELETE_DIRECTIONS = "DELETE FROM account_directions WHERE account_id = ?;";
	private static final String DELETE_TYPES = "DELETE FROM account_types WHERE account_id = ?;";

	public long createRoot(String username, String password, String fio, String name) {
		validateNotBlank(username);
		validateNotBlank(password);
		validateNotBlank(fio);
		validateNotBlank(name);

		Long generatedId = transactionTemplate.execute(status -> {
			long accountId = insertRoot(username, password, fio, name);
			insertAccountDirections(accountId);
			insertAccountTypes(accountId);
			return accountId;
		});

		if(generatedId == null){
			throw new IllegalStateException("Транзакция создания root-аккаунта вернула null");
		}

		return generatedId;
	}

	private long insertRoot(String username,String password,String fio,String name) {
		KeyHolder keyHolder = new GeneratedKeyHolder();

		jdbcTemplate.update(connection -> {
			PreparedStatement ps = connection.prepareStatement(INSERT_ACCOUNT,Statement.RETURN_GENERATED_KEYS);
			ps.setString(1,username);                               // username
			ps.setString(2,name);                                   // name
			ps.setString(3,fio);                                    // fio
			ps.setString(4,password);                               // password
			ps.setDate(5,Date.valueOf(LocalDate.of(1992,6,26)));  // birthday
			ps.setString(6,"root@gmail.com");                       // email
			ps.setString(7,"88005553535");                          // telefon
			ps.setNull(8,Types.VARCHAR);                            // comment
			ps.setInt(9,4);                                         // permission_id
			ps.setString(10,"[]");                                  // object_json
			ps.setString(11,"[1,2,4,6,7]");                         // direction_json
			ps.setString(12,"[1,2,3,4,5,6,7,8,9,10,11,12,13]");     // object_types
			ps.setInt(13,0);                                        // disabled
			ps.setInt(14,0);                                        // del
			ps.setString(15,"#000000");                             // color
			ps.setInt(16,-1);                                       // chief_id
			ps.setInt(17,1);                                        // is_chief
			ps.setNull(18,Types.BIGINT);                            // chat_id
			ps.setNull(19,Types.BIGINT);                            // viewer_id
			ps.setInt(20,0);                                        // bot_action
			ps.setInt(21,0);                                        // bot_action_step
			ps.setInt(22,0);                                        // bot_cancel
			ps.setNull(23,Types.VARCHAR);                           // landline_phone
			ps.setInt(24,1);                                        // is_personal_vertical
			ps.setNull(25,Types.INTEGER);                           // office_id// office_id = NULL

			return ps;
		},keyHolder);

		Number key = keyHolder.getKey();

		if (key == null) {
			throw new IllegalArgumentException("Не удалось получить сгенерированный ID");
		}

		long accountId = key.longValue();

		return accountId;
	}

	private void insertAccountDirections(long accountId) {

		validateAccountId(accountId);

		int[] directions = {1,2,4,6,7};

		jdbcTemplate.batchUpdate(INSERT_DIRECTION,new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement ps,int i) throws SQLException {
				ps.setLong(1,accountId);
				ps.setInt(2,directions[i]);
			}

			@Override
			public int getBatchSize( ) {
				return directions.length;
			}
		});
	}

	private void insertAccountTypes(long accountId) {

		validateAccountId(accountId);

		int[] type = {1,2,3,4,5,6,7,8,9,10,11,12,13};

		jdbcTemplate.batchUpdate(INSERT_TYPE,new BatchPreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement ps,int i) throws SQLException {
				ps.setLong(1,accountId);
				ps.setInt(2,type[i]);
			}

			@Override
			public int getBatchSize( ) {
				return type.length;
			}
		});
	}

	public void cleanup(long accountId) {

		validateAccountId(accountId);

		transactionTemplate.executeWithoutResult(status -> {
			jdbcTemplate.update(DELETE_TYPES,accountId);
			jdbcTemplate.update(DELETE_DIRECTIONS,accountId);
			jdbcTemplate.update(DELETE_ACCOUNT,accountId);
		});
	}

}