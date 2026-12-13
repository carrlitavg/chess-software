package software.ulpgc.chess.login.architecture.usecases;

import software.ulpgc.chess.login.architecture.ports.PasswordHasher;

public class FakePasswordHasher implements PasswordHasher {
    @Override
    public String hash(String password) {
        return "hashed-" + password;
    }

    @Override
    public boolean matches(String password, String hash) {
        return hash.equals(hash(password));
    }
}
