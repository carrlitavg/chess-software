package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.ports.CredentialsClient;

import java.util.HashMap;
import java.util.Map;

public class FakeCredentialsClient implements CredentialsClient {
    public final Map<String, String> passwords = new HashMap<>();

    @Override
    public void register(String userId, String username, String password) {
        passwords.put(userId, password);
    }

    @Override
    public void delete(String userId, String password) {
        if (!password.equals(passwords.get(userId))) {
            throw new WrongPasswordException("Wrong password");
        }
        passwords.remove(userId);
    }
}
