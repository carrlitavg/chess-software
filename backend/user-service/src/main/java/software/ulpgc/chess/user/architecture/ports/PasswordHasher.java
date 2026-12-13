package software.ulpgc.chess.user.architecture.ports;

public interface PasswordHasher {
    String hash(String password);

    boolean matches(String password, String hash);
}
