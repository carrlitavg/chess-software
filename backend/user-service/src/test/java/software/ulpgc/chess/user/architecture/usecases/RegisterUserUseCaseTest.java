package software.ulpgc.chess.user.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.user.architecture.domain.UsernameTakenException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.infrastructure.adapters.SqliteUserStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class RegisterUserUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void registered_user_should_be_saved_with_its_player_and_its_password_sent_to_login() {
        SqliteUserStore store = new SqliteUserStore(folder.resolve("test.db"));
        FakeCredentialsClient credentials = new FakeCredentialsClient();
        String id = new RegisterUserUseCase(store, new FakePlayerClient(), credentials).execute("Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234");
        User user = store.load(id);
        assertEquals("Carlita", user.username());
        assertEquals("player1", user.playerId());
        assertEquals("1234", credentials.passwords.get(id));
    }

    @Test
    void registering_a_taken_username_should_fail_ignoring_case() {
        RegisterUserUseCase useCase = new RegisterUserUseCase(new SqliteUserStore(folder.resolve("test.db")), new FakePlayerClient(), new FakeCredentialsClient());
        useCase.execute("Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234");
        assertThrows(UsernameTakenException.class, () -> useCase.execute("carlita", "Otra", Gender.OTHER, 30, "https://other.png", "abcd"));
    }
}
