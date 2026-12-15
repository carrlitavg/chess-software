package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.UsernameTakenException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.CredentialsClient;
import software.ulpgc.chess.user.architecture.ports.PlayerClient;
import software.ulpgc.chess.user.architecture.ports.UserStore;

import java.util.UUID;

public class RegisterUserUseCase {
    private final UserStore store;
    private final PlayerClient playerClient;
    private final CredentialsClient credentialsClient;

    public RegisterUserUseCase(UserStore store, PlayerClient playerClient, CredentialsClient credentialsClient) {
        this.store = store;
        this.playerClient = playerClient;
        this.credentialsClient = credentialsClient;
    }

    public String execute(String username, String name, Gender gender, int age, String photo, String password) {
        if (isTaken(username)) {
            throw new UsernameTakenException("Username already taken: " + username);
        }
        User user = new User(UUID.randomUUID().toString(), username, name, gender, age, photo, playerClient.create(username));
        credentialsClient.register(user.id(), username, password);
        store.save(user);
        return user.id();
    }

    private boolean isTaken(String username) {
        return store.loadAll().stream().anyMatch(user -> user.hasUsername(username));
    }
}
