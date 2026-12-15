package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Session;
import software.ulpgc.chess.login.infrastructure.adapters.SqliteSessionStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class LogoutUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void after_logout_the_session_should_not_exist() {
        SqliteSessionStore store = new SqliteSessionStore(folder.resolve("test.db"));
        store.save(new Session("session1", "user1", System.currentTimeMillis()));
        new LogoutUseCase(store).execute("session1");
        assertThrows(SessionNotFoundException.class, () -> store.load("session1"));
    }

    @Test
    void logout_of_a_session_that_does_not_exist_should_fail() {
        LogoutUseCase logout = new LogoutUseCase(new SqliteSessionStore(folder.resolve("test.db")));
        assertThrows(SessionNotFoundException.class, () -> logout.execute("missing"));
    }
}
