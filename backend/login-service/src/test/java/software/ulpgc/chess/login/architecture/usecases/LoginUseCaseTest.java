package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.infrastructure.adapters.SqliteCredentialsStore;
import software.ulpgc.chess.login.infrastructure.adapters.SqliteSessionStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class LoginUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void with_the_right_credentials_a_session_of_the_user_should_be_saved() {
        SqliteSessionStore sessions = new SqliteSessionStore(folder.resolve("test.db"));
        String id = new LoginUseCase(credentials(), sessions, new FakePasswordHasher()).execute("carlita", "1234");
        assertEquals("user1", sessions.load(id).userId());
    }

    @Test
    void with_a_wrong_password_login_should_fail() {
        LoginUseCase login = new LoginUseCase(credentials(), new SqliteSessionStore(folder.resolve("test.db")), new FakePasswordHasher());
        assertThrows(WrongCredentialsException.class, () -> login.execute("Carlita", "wrong"));
    }

    @Test
    void with_a_username_that_does_not_exist_login_should_fail() {
        LoginUseCase login = new LoginUseCase(credentials(), new SqliteSessionStore(folder.resolve("test.db")), new FakePasswordHasher());
        assertThrows(WrongCredentialsException.class, () -> login.execute("nobody", "1234"));
    }

    private SqliteCredentialsStore credentials() {
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("test.db"));
        store.save(new Credentials("user1", "Carlita", "hashed-1234"));
        return store;
    }
}
