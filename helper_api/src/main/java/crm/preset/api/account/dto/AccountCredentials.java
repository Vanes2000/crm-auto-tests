package crm.preset.api.account.dto;

public record AccountCredentials(String username, String password) {

	public AccountCredentials {
		if(username == null || username.isBlank()){
			throw new IllegalArgumentException("username не должен быть пустым, получено: " + username);
		}
		if(password == null || password.isBlank()){
			throw new IllegalArgumentException("password не должен быть пустым, получено: " + password);
		}
	}
}