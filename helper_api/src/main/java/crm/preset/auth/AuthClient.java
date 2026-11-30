package crm.preset.auth;

public interface AuthClient  {
    String signIn(long accountId, String login, String password);
    String getToken(long accountId);
}