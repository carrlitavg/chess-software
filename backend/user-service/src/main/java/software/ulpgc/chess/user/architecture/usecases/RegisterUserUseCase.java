package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.UsernameTakenException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.PasswordHasher;
import software.ulpgc.chess.user.architecture.ports.PlayerClient;
import software.ulpgc.chess.user.architecture.ports.UserStore;

import java.util.UUID;

public class RegisterUserUseCase {
    private final UserStore store;
    private final PlayerClient playerClient;
    private final PasswordHasher hasher;

    public RegisterUserUseCase(UserStore store, PlayerClient playerClient, PasswordHasher hasher) {
        this.store = store;
        this.playerClient = playerClient;
        this.hasher = hasher;
    }

    public String execute(String username, String name, Gender gender, int age, String photo, String password) {
        if (isTaken(username)) {
            throw new UsernameTakenException("Username already taken: " + username);
        }
        User user = new User(UUID.randomUUID().toString(), username, name, gender, age, photo, hasher.hash(password), playerClient.create(username));
        store.save(user);
        return user.id();
    }

    private boolean isTaken(String username) {
        return store.loadAll().stream().anyMatch(user -> user.hasUsername(username));
    }
}
