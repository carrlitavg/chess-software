package software.ulpgc.chess.login.architecture.ports;

public interface PasswordHasher {
    String hash(String password);

    boolean matches(String password, String hash);
}
