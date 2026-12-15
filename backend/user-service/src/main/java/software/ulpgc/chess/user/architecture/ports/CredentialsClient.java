package software.ulpgc.chess.user.architecture.ports;

public interface CredentialsClient {
    void register(String userId, String username, String password);
    void delete(String userId, String password);
}
