package crm.preset.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import javax.sql.DataSource;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class DbConfig {

	private final HikariDataSource dataSource;
	private final JdbcTemplate jdbcTemplate;
	private final TransactionTemplate transactionTemplate;

	public DbConfig() {

		Properties props = new Properties();

		try (InputStream input = getClass()
				.getClassLoader()
				.getResourceAsStream("db.properties")) {

			if (input == null) {
				throw new IllegalStateException(
						"db.properties не найден в classpath"
				);
			}

			props.load(input);

		} catch (IOException e) {
			throw new IllegalStateException(
					"Не удалось загрузить db.properties", e
			);
		}

		String url = requireProperty(props, "db.url");
		String username = requireProperty(props, "db.username");
		String password = requireProperty(props, "db.password");

		HikariConfig config = new HikariConfig();

		config.setJdbcUrl(url);
		config.setUsername(username);
		config.setPassword(password);
		config.setDriverClassName("com.mysql.cj.jdbc.Driver");

		config.setMaximumPoolSize(
				Integer.parseInt(
						props.getProperty("db.pool.maximum-size", "3")
				)
		);

		config.setMinimumIdle(
				Integer.parseInt(
						props.getProperty("db.pool.minimum-idle", "1")
				)
		);

		config.setConnectionTimeout(
				Long.parseLong(
						props.getProperty("db.pool.connection-timeout", "5000")
				)
		);

		this.dataSource = new HikariDataSource(config);
		this.jdbcTemplate = new JdbcTemplate(dataSource);

		this.transactionTemplate = new TransactionTemplate(
				new DataSourceTransactionManager(dataSource)
		);
	}

	private String requireProperty(Properties props, String key) {
		String value = props.getProperty(key);

		if (value == null || value.isBlank()) {
			throw new IllegalStateException(
					"Обязательное свойство отсутствует или не заполнено: " + key
			);
		}

		return value;
	}

	public DataSource dataSource() {
		return dataSource;
	}

	public JdbcTemplate jdbcTemplate() {
		return jdbcTemplate;
	}

	public TransactionTemplate transactionTemplate() {
		return transactionTemplate;
	}

	public void close() {
		dataSource.close();
	}
}

