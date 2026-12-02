package crm.preset.db.account;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

@Repository
public class AccountRepository {

	private JdbcTemplate jdbcTemplate;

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

	private static final String INSERT_DIRECTION  = "INSERT INTO account_directions (" +
			"account_id,direction_id) VALUES" +
			"(?,?);";

	KeyHolder keyHolder = new GeneratedKeyHolder();

	public long insertRoot(String username,String password,String fio,String name) {
		jdbcTemplate.update(connection -> {
			PreparedStatement ps = connection.prepareStatement(INSERT_ACCOUNT,Statement.RETURN_GENERATED_KEYS);
			ps.setString(1,username);
			ps.setString(2,password);
			ps.setString(3,fio);
			ps.setString(4,name);

			return ps;
		},  keyHolder);

		Number key = keyHolder.getKey();

		if (key != null) {
			throw new IllegalArgumentException("Не удалось получить сгенерированный ID");
		}

		long accountId = key.longValue();

		return accountId;
	}

	public void insertRootDirection(long accountId){
		jdbcTemplate.update(INSERT_ACCOUNT,accountId, 1);

	}

}
